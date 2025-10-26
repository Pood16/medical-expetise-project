package org.medical.experties.enhanced_medical_tele_experties.controller.generalist.consultation.request;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Consultation;
import org.medical.experties.enhanced_medical_tele_experties.entity.Specialist;
import org.medical.experties.enhanced_medical_tele_experties.enums.Specialty;
import org.medical.experties.enhanced_medical_tele_experties.service.ConsultationService;
import org.medical.experties.enhanced_medical_tele_experties.service.ExpertiseService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@WebServlet("/generalist/select-specialist")
public class SelectSpecialistServlet extends HttpServlet {
    
    private ExpertiseService expertiseService;
    private ConsultationService consultationService;
    
    @Override
    public void init() throws ServletException {
        ServiceFactory factory = ServiceFactory.getInstance();
        this.expertiseService = factory.getExpertiseService();
        this.consultationService = factory.getConsultationService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String consultationIdParam = request.getParameter("consultationId");
        String specialtyParam = request.getParameter("specialty");
        
        if (consultationIdParam == null || specialtyParam == null) {
            response.sendRedirect(request.getContextPath() + "/generalist/consultations");
            return;
        }
        
        try {
            int consultationId = Integer.parseInt(consultationIdParam);
            Specialty specialty = Specialty.valueOf(specialtyParam);
            
            Optional<Consultation> consultationOpt = consultationService.getConsultationByIdWithRelationships(consultationId);
            if (consultationOpt.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/generalist/consultations");
                return;
            }
            
            // Use Stream API to filter specialists by specialty and sort by fee
            List<Specialist> specialists = expertiseService.getSpecialistsBySpecialty(specialty)
                .stream()
                .filter(s -> s.getFee() != null) // Only specialists with set fees
                .sorted(Comparator.comparing(Specialist::getFee))
                .collect(Collectors.toList());
            
            request.setAttribute("consultation", consultationOpt.get());
            request.setAttribute("specialty", specialty);
            request.setAttribute("specialists", specialists);
            request.getRequestDispatcher("/WEB-INF/views/generalist/specialist-selection.jsp").forward(request, response);
            
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/generalist/consultations");
        }
    }
}