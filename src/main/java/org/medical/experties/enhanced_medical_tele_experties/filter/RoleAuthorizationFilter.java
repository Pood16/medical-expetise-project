package org.medical.experties.enhanced_medical_tele_experties.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.enums.Role;
import org.medical.experties.enhanced_medical_tele_experties.util.SessionUtil;

import java.io.IOException;

@WebFilter(urlPatterns = {"/nurse/*", "/generalist/*", "/specialist/*"})
public class RoleAuthorizationFilter implements Filter {
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        String requestURI = httpRequest.getRequestURI();
        String contextPath = httpRequest.getContextPath();
        String path = requestURI.substring(contextPath.length());
        
        Role requiredRole = getRequiredRole(path);
        
        if (requiredRole != null && !SessionUtil.hasRole(httpRequest, requiredRole)) {
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied");
            return;
        }
        
        chain.doFilter(request, response);
    }
    
    private Role getRequiredRole(String path) {
        if (path.startsWith("/nurse/")) {
            return Role.NURSE;
        } else if (path.startsWith("/generalist/")) {
            return Role.GENERALIST;
        } else if (path.startsWith("/specialist/")) {
            return Role.SPECIALIST;
        }
        return null;
    }
}