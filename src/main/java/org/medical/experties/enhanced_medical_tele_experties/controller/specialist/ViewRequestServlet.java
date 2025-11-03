package org.medical.experties.enhanced_medical_tele_experties.controller.specialist;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.ExpertiseRequest;
import org.medical.experties.enhanced_medical_tele_experties.entity.Specialist;
import org.medical.experties.enhanced_medical_tele_experties.service.ExpertiseService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;
import org.medical.experties.enhanced_medical_tele_experties.util.SessionUtil;

import java.io.IOException;

@WebServlet("/specialist/view")
public class ViewRequestServlet extends HttpServlet {
    
    private ExpertiseService expertiseService;
    
    @Override
    public void init() throws ServletException {
        this.expertiseService = ServiceFactory.getInstance().getExpertiseService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        Specialist specialist = SessionUtil.getLoggedInSpecialist(request);
        if (specialist == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String requestIdParam = request.getParameter("id");
        if (requestIdParam == null) {
            response.sendRedirect(request.getContextPath() + "/specialist/dashboard");
            return;
        }
        
        try {
            int requestId = Integer.parseInt(requestIdParam);
            ExpertiseRequest expertiseRequest = expertiseService.getRequestByIdWithRelationships(requestId);
            
            if (expertiseRequest == null || expertiseRequest.getSpecialist().getId() != specialist.getId()) {
                response.sendRedirect(request.getContextPath() + "/specialist/dashboard");
                return;
            }
            
            request.setAttribute("expertiseRequest", expertiseRequest);
            request.getRequestDispatcher("/WEB-INF/views/specialist/view-request.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/specialist/dashboard");
        }
    }
}