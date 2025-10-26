package org.medical.experties.enhanced_medical_tele_experties.controller.generalist.consultation.request;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Consultation;
import org.medical.experties.enhanced_medical_tele_experties.entity.TimeSlot;
import org.medical.experties.enhanced_medical_tele_experties.service.ConsultationService;
import org.medical.experties.enhanced_medical_tele_experties.service.ExpertiseService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;
import org.medical.experties.enhanced_medical_tele_experties.service.SpecialistService;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@WebServlet("/generalist/select-timeslot")
public class SelectTimeSlotServlet extends HttpServlet {
    
    private ConsultationService consultationService;
    private SpecialistService specialistService;
    private ExpertiseService expertiseService;
    
    @Override
    public void init() throws ServletException {
        ServiceFactory factory = ServiceFactory.getInstance();
        this.consultationService = factory.getConsultationService();
        this.specialistService = factory.getSpecialistService();
        this.expertiseService = factory.getExpertiseService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String consultationIdParam = request.getParameter("consultationId");
        String specialistIdParam = request.getParameter("specialistId");
        
        if (consultationIdParam == null || specialistIdParam == null) {
            response.sendRedirect(request.getContextPath() + "/generalist/consultations");
            return;
        }
        
        try {
            int consultationId = Integer.parseInt(consultationIdParam);
            int specialistId = Integer.parseInt(specialistIdParam);
            
            Optional<Consultation> consultationOpt = consultationService.getConsultationByIdWithRelationships(consultationId);
            if (consultationOpt.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/generalist/consultations");
                return;
            }
            
            // Get available time slots for the specialist
            List<TimeSlot> availableSlots = expertiseService.getAvailableTimeSlots(specialistId);
            
            request.setAttribute("consultation", consultationOpt.get());
            request.setAttribute("specialistId", specialistId);
            request.setAttribute("availableSlots", availableSlots);
            request.getRequestDispatcher("/WEB-INF/views/generalist/timeslot-selection.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/generalist/consultations");
        }
    }
}