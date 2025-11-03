package org.medical.experties.enhanced_medical_tele_experties.controller.specialist;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.ExpertiseRequest;
import org.medical.experties.enhanced_medical_tele_experties.entity.ExpertiseResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Specialist;
import org.medical.experties.enhanced_medical_tele_experties.enums.ExpertiseRequestStatus;
import org.medical.experties.enhanced_medical_tele_experties.service.ExpertiseService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;
import org.medical.experties.enhanced_medical_tele_experties.util.SessionUtil;

import java.io.IOException;

@WebServlet("/specialist/response")
public class ResponseServlet extends HttpServlet {

    private ExpertiseService expertiseService;

    @Override
    public void init(){
        this.expertiseService = ServiceFactory.getInstance().getExpertiseService();
    }

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        Specialist specialist = SessionUtil.getLoggedInSpecialist(request);
        if (specialist == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        int requestId = Integer.parseInt(request.getParameter("requestId"));
        ExpertiseRequest targetRequest = expertiseService.getRequestByIdWithRelationships(requestId);
        request.setAttribute("targetRequest", targetRequest);
        request.getRequestDispatcher("/WEB-INF/views/specialist/response.jsp").forward(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        Specialist specialist = SessionUtil.getLoggedInSpecialist(request);
        if (specialist == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String requestIdStr = request.getParameter("requestId");
        if (requestIdStr == null || requestIdStr.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/specialist/dashboard");
            return;
        }

        int requestId;
        try {
            requestId = Integer.parseInt(requestIdStr);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/specialist/dashboard");
            return;
        }

        String specialistOpinion = request.getParameter("specialistOpinion");
        String specialistRecommendations = request.getParameter("specialistRecommendations");

        if (specialistOpinion == null || specialistOpinion.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/specialist/response?requestId=" + requestId);
            return;
        }

        ExpertiseRequest targetRequest = expertiseService.getRequestByIdWithRelationships(requestId);
        if (targetRequest == null) {
            response.sendRedirect(request.getContextPath() + "/specialist/dashboard");
            return;
        }

        expertiseService.respondToExpertise(requestId, specialistOpinion, specialistRecommendations);

        request.getSession().setAttribute("success", "Response created successfully");

        response.sendRedirect(request.getContextPath() + "/specialist/dashboard");

    }
}
