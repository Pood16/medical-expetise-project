package org.medical.experties.enhanced_medical_tele_experties.controller.specialist;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.ExpertiseRequest;
import org.medical.experties.enhanced_medical_tele_experties.entity.Specialist;
import org.medical.experties.enhanced_medical_tele_experties.enums.Role;
import org.medical.experties.enhanced_medical_tele_experties.service.ExpertiseService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;
import org.medical.experties.enhanced_medical_tele_experties.util.SessionUtil;

import java.io.IOException;
import java.util.List;

@WebServlet({"/specialist/dashboard"})
public class DashboardServlet extends HttpServlet {
    
    private ExpertiseService expertiseService;
    
    @Override
    public void init() throws ServletException {
        this.expertiseService = ServiceFactory.getInstance().getExpertiseService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        Specialist specialist = SessionUtil.getLoggedInSpecialist(request);
        if (specialist == null){
            response.sendRedirect(request.getContextPath()+"/login");
        }
        List<ExpertiseRequest> requests = expertiseService.getExpertiseRequestsWithRelationships(specialist.getId());
        request.setAttribute("requests", requests);
        request.setAttribute("specialist", specialist);
        request.setAttribute("user", SessionUtil.getCurrentUser(request));
        request.getRequestDispatcher("/WEB-INF/views/specialist/dashboard.jsp").forward(request, response);
    }

}