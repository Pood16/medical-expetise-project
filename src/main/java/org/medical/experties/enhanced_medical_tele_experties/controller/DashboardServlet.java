package org.medical.experties.enhanced_medical_tele_experties.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.enums.Role;
import org.medical.experties.enhanced_medical_tele_experties.util.SessionUtil;

import java.io.IOException;

@WebServlet({"/generalist/dashboard", "/specialist/dashboard"})
public class DashboardServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        Role userRole = SessionUtil.getCurrentUserRole(request);
        String viewPath = getDashboardView(userRole);
        
        request.setAttribute("user", SessionUtil.getCurrentUser(request));
        request.getRequestDispatcher(viewPath).forward(request, response);
    }
    
    private String getDashboardView(Role role) {
        switch (role) {
            case GENERALIST:
                return "/WEB-INF/views/generalist/dashboard.jsp";
            case SPECIALIST:
                return "/WEB-INF/views/specialist/dashboard.jsp";
            default:
                return "/WEB-INF/views/login.jsp";
        }
    }
}