package org.medical.experties.enhanced_medical_tele_experties.controller.generalist.consultation.request;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Consultation;
import org.medical.experties.enhanced_medical_tele_experties.entity.ExpertiseRequest;
import org.medical.experties.enhanced_medical_tele_experties.enums.ConsultationStatus;
import org.medical.experties.enhanced_medical_tele_experties.enums.Priority;
import org.medical.experties.enhanced_medical_tele_experties.service.ConsultationService;
import org.medical.experties.enhanced_medical_tele_experties.service.ExpertiseService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/generalist/expertise-form")
public class ExpertiseFormServlet extends HttpServlet {
    
    private ConsultationService consultationService;
    private ExpertiseService expertiseService;
    
    @Override
    public void init() throws ServletException {
        ServiceFactory factory = ServiceFactory.getInstance();
        this.consultationService = factory.getConsultationService();
        this.expertiseService = factory.getExpertiseService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String consultationIdParam = request.getParameter("consultationId");
        String specialistIdParam = request.getParameter("specialistId");
        String timeSlotIdParam = request.getParameter("timeSlotId");
        
        if (consultationIdParam == null || specialistIdParam == null || timeSlotIdParam == null) {
            response.sendRedirect(request.getContextPath() + "/generalist/consultations");
            return;
        }
        
        try {
            int consultationId = Integer.parseInt(consultationIdParam);
            int specialistId = Integer.parseInt(specialistIdParam);
            int timeSlotId = Integer.parseInt(timeSlotIdParam);
            
            Optional<Consultation> consultationOpt = consultationService.getConsultationByIdWithRelationships(consultationId);
            if (consultationOpt.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/generalist/consultations");
                return;
            }
            
            request.setAttribute("consultation", consultationOpt.get());
            request.setAttribute("specialistId", specialistId);
            request.setAttribute("timeSlotId", timeSlotId);
            request.setAttribute("priorities", Priority.values());
            request.getRequestDispatcher("/WEB-INF/views/generalist/expertise-form.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/generalist/consultations");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            int consultationId = Integer.parseInt(request.getParameter("consultationId"));
            int specialistId = Integer.parseInt(request.getParameter("specialistId"));
            int timeSlotId = Integer.parseInt(request.getParameter("timeSlotId"));
            String question = request.getParameter("question");
            Priority priority = Priority.valueOf(request.getParameter("priority"));
            
            // Create expertise request
            ExpertiseRequest expertiseRequest = expertiseService.createExpertiseRequest(
                consultationId, specialistId, timeSlotId, question, priority);
            
            // Update consultation status to AWAITING_SPECIALIST_APPROVE
            consultationService.updateConsultationStatus(consultationId, ConsultationStatus.AWAITING_SPECIALIST_APPROVE);
            
            request.getSession().setAttribute("success", "Expertise request submitted successfully");
            response.sendRedirect(request.getContextPath() + "/generalist/consultations");
            
        } catch (Exception e) {
            request.getSession().setAttribute("error", "Error submitting expertise request: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/generalist/consultations");
        }
    }
}