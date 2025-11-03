package org.medical.experties.enhanced_medical_tele_experties.controller.generalist.consultation.request;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Consultation;
import org.medical.experties.enhanced_medical_tele_experties.enums.Specialty;
import org.medical.experties.enhanced_medical_tele_experties.service.ConsultationService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;

import java.io.IOException;
import java.util.Optional;
//
@WebServlet("/generalist/request-expertise")
public class RequestExpertiseServlet extends HttpServlet {
    
    private ConsultationService consultationService;
    
    @Override
    public void init() throws ServletException {
        this.consultationService = ServiceFactory.getInstance().getConsultationService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String consultationIdParam = request.getParameter("consultationId");
        if (consultationIdParam == null) {
            response.sendRedirect(request.getContextPath() + "/generalist/consultations");
            return;
        }
        
        try {
            int consultationId = Integer.parseInt(consultationIdParam);
            Optional<Consultation> consultationOpt = consultationService.getConsultationByIdWithRelationships(consultationId);

            Consultation consultation = consultationOpt.get();

            request.setAttribute("consultation", consultation);
            request.setAttribute("specialties", Specialty.values());
            request.getRequestDispatcher("/WEB-INF/views/generalist/specialty-selection.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/generalist/consultations");
        }
    }
}