package org.medical.experties.enhanced_medical_tele_experties.util;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.medical.experties.enhanced_medical_tele_experties.entity.User;
import org.medical.experties.enhanced_medical_tele_experties.entity.Specialist;
import org.medical.experties.enhanced_medical_tele_experties.entity.Generalist;
import org.medical.experties.enhanced_medical_tele_experties.entity.Nurse;
import org.medical.experties.enhanced_medical_tele_experties.enums.Role;

public class SessionUtil {
    
    public static boolean isAuthenticated(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return session != null && session.getAttribute("user") != null;
    }
    
    public static User getCurrentUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            return (User) session.getAttribute("user");
        }
        return null;
    }
    
    public static Integer getCurrentUserId(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            return (Integer) session.getAttribute("userId");
        }
        return null;
    }
    
    public static Role getCurrentUserRole(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            return (Role) session.getAttribute("userRole");
        }
        return null;
    }
    
    public static boolean hasRole(HttpServletRequest request, Role requiredRole) {
        Role userRole = getCurrentUserRole(request);
        return userRole != null && userRole.equals(requiredRole);
    }
    
    public static Specialist getLoggedInSpecialist(HttpServletRequest request) {
        User user = getCurrentUser(request);
        if (user instanceof Specialist) {
            return (Specialist) user;
        }
        return null;
    }
    
    public static Generalist getLoggedInGeneralist(HttpServletRequest request) {
        User user = getCurrentUser(request);
        if (user instanceof Generalist) {
            return (Generalist) user;
        }
        return null;
    }
    
    public static Nurse getLoggedInNurse(HttpServletRequest request) {
        User user = getCurrentUser(request);
        if (user instanceof Nurse) {
            return (Nurse) user;
        }
        return null;
    }
}