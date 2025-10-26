package org.medical.experties.enhanced_medical_tele_experties.controller.generalist.consultation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Consultation;
import org.medical.experties.enhanced_medical_tele_experties.service.ConsultationService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;

import java.io.IOException;
import java.util.Optional;
// view consultation
@WebServlet("/generalist/consultation/view")
public class GeneralistConsultationViewServlet extends HttpServlet {
    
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
            request.getRequestDispatcher("/WEB-INF/views/generalist/view-consultation.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            request.getSession().setAttribute("error", "Invalid consultation ID");
            response.sendRedirect(request.getContextPath() + "/generalist/consultations");
        }
    }
}