package org.medical.experties.enhanced_medical_tele_experties.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.util.SessionUtil;

import java.io.IOException;

@WebServlet({"", "/", "/home"})
public class HomeServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        if (SessionUtil.isAuthenticated(request)) {
            String redirectUrl = getRedirectUrlByRole(SessionUtil.getCurrentUserRole(request));
            response.sendRedirect(request.getContextPath() + redirectUrl);
        } else {
            response.sendRedirect(request.getContextPath() + "/login");
        }
    }
    
    private String getRedirectUrlByRole(org.medical.experties.enhanced_medical_tele_experties.enums.Role role) {
        switch (role) {
            case NURSE:
                return "/nurse/dashboard";
            case GENERALIST:
                return "/generalist/dashboard";
            case SPECIALIST:
                return "/specialist/dashboard";
            default:
                return "/login";
        }
    }
}