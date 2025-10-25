package org.medical.experties.enhanced_medical_tele_experties.controller.auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.medical.experties.enhanced_medical_tele_experties.entity.User;
import org.medical.experties.enhanced_medical_tele_experties.service.AuthenticationService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;
import org.medical.experties.enhanced_medical_tele_experties.util.CSRFUtil;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    
    private AuthenticationService authService;
    
    @Override
    public void init() throws ServletException {
        this.authService = ServiceFactory.getInstance().getAuthenticationService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        String csrfToken = CSRFUtil.generateToken();
        HttpSession session = request.getSession();
        session.setAttribute("csrfToken", csrfToken);

        request.setAttribute("csrfToken", csrfToken);
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();

        if (!CSRFUtil.validateToken(request, session)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Invalid CSRF token");
            return;
        }
        
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || password == null || email.trim().isEmpty() || password.trim().isEmpty()) {
            request.setAttribute("error", "Email and password are required");
            request.setAttribute("csrfToken", session.getAttribute("csrfToken"));
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            return;
        }

        Optional<User> userOpt = authService.authenticate(email.trim(), password);
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            session.invalidate();
            session = request.getSession(true);
            session.setAttribute("user", user);
            session.setAttribute("userId", user.getId());
            session.setAttribute("userRole", user.getRole());
            session.setAttribute("userEmail", user.getEmail());
            String redirectUrl = getRedirectUrlByRole(user);
            response.sendRedirect(request.getContextPath() + redirectUrl);
        } else {
            request.setAttribute("error", "Invalid email or password");
            request.setAttribute("csrfToken", CSRFUtil.generateToken());
            session.setAttribute("csrfToken", request.getAttribute("csrfToken"));
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }
    }
    
    private String getRedirectUrlByRole(User user) {
        switch (user.getRole()) {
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