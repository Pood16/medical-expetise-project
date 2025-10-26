package org.medical.experties.enhanced_medical_tele_experties.controller.generalist.consultation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Consultation;
import org.medical.experties.enhanced_medical_tele_experties.enums.ProcedureType;
import org.medical.experties.enhanced_medical_tele_experties.service.ConsultationService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;
import org.medical.experties.enhanced_medical_tele_experties.util.CSRFUtil;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

//Treat consultation
@WebServlet("/generalist/consultation/treat")
public class GeneralistConsultationTreatServlet extends HttpServlet {
    
    private ConsultationService consultationService;
    
    @Override
    public void init() throws ServletException {
        ServiceFactory factory = ServiceFactory.getInstance();
        this.consultationService = factory.getConsultationService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String consultationIdParam = request.getParameter("id");
        if (consultationIdParam == null) {
            request.getSession().setAttribute("error", "Consultation ID is required");
            response.sendRedirect(request.getContextPath() + "/generalist/consultations");
            return;
        }
        
        try {
            int consultationId = Integer.parseInt(consultationIdParam);
            Optional<Consultation> consultationOpt = consultationService.getConsultationByIdWithRelationships(consultationId);
            
            if (consultationOpt.isEmpty()) {
                request.getSession().setAttribute("error", "Consultation not found");
                response.sendRedirect(request.getContextPath() + "/generalist/consultations");
                return;
            }
            
            request.setAttribute("consultation", consultationOpt.get());
            request.setAttribute("procedureTypes", ProcedureType.values());
            request.getRequestDispatcher("/WEB-INF/views/generalist/treat-consultation.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            request.getSession().setAttribute("error", "Invalid consultation ID");
            response.sendRedirect(request.getContextPath() + "/generalist/consultations");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        if (!CSRFUtil.validateToken(request, request.getSession())) {
            request.getSession().setAttribute("error", "Invalid request");
            response.sendRedirect(request.getContextPath() + "/generalist/consultations");
            return;
        }
        
        try {
            int consultationId = Integer.parseInt(request.getParameter("consultationId"));
            String diagnostic = request.getParameter("diagnostic");
            String treatment = request.getParameter("treatment");

            String[] selectedProcedures = request.getParameterValues("procedures");
            List<String> procedureTypes = selectedProcedures != null ? Arrays.asList(selectedProcedures) : List.of();
            
            consultationService.completeConsultationWithProcedures(consultationId, diagnostic, treatment, procedureTypes);
            
            request.getSession().setAttribute("success", "Consultation completed successfully");
        } catch (Exception e) {
            request.getSession().setAttribute("error", "Error completing consultation: " + e.getMessage());
        }
        
        response.sendRedirect(request.getContextPath() + "/generalist/consultations");
    }
}