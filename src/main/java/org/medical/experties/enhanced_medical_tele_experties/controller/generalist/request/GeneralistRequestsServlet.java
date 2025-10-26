package org.medical.experties.enhanced_medical_tele_experties.controller.generalist.request;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.ExpertiseRequest;
import org.medical.experties.enhanced_medical_tele_experties.entity.Generalist;
import org.medical.experties.enhanced_medical_tele_experties.service.ExpertiseService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;
import org.medical.experties.enhanced_medical_tele_experties.util.SessionUtil;

import java.io.IOException;
import java.util.List;

@WebServlet("/generalist/requests")
public class GeneralistRequestsServlet extends HttpServlet {
    
    private ExpertiseService expertiseService;
    
    @Override
    public void init() throws ServletException {
        this.expertiseService = ServiceFactory.getInstance().getExpertiseService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        Generalist generalist = SessionUtil.getLoggedInGeneralist(request);
        if (generalist == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        List<ExpertiseRequest> requests = expertiseService.getExpertiseRequestsByGeneralist(generalist.getId());
        
        request.setAttribute("requests", requests);
        request.getRequestDispatcher("/WEB-INF/views/generalist/requests.jsp").forward(request, response);
    }
}