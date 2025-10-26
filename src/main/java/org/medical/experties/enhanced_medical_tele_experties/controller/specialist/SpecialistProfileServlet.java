package org.medical.experties.enhanced_medical_tele_experties.controller.specialist;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Specialist;
import org.medical.experties.enhanced_medical_tele_experties.entity.TimeSlot;
import org.medical.experties.enhanced_medical_tele_experties.enums.Specialty;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;
import org.medical.experties.enhanced_medical_tele_experties.service.SpecialistService;
import org.medical.experties.enhanced_medical_tele_experties.util.SessionUtil;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet("/specialist/profile")
public class SpecialistProfileServlet extends HttpServlet {
    
    private SpecialistService specialistService;
    
    @Override
    public void init() throws ServletException {
        this.specialistService = ServiceFactory.getInstance().getSpecialistService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        Specialist specialist = SessionUtil.getLoggedInSpecialist(request);
        if (specialist == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        List<TimeSlot> timeSlots = specialistService.getTimeSlotsBySpecialist(specialist.getId());
        
        request.setAttribute("specialist", specialist);
        request.setAttribute("timeSlots", timeSlots);
        request.setAttribute("specialties", Specialty.values());
        request.getRequestDispatcher("/WEB-INF/views/specialist/profile.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        Specialist specialist = SessionUtil.getLoggedInSpecialist(request);
        if (specialist == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String action = request.getParameter("action");
        
        try {
            if ("updateProfile".equals(action)) {
                updateProfile(request, specialist.getId());
            } else if ("createTimeSlot".equals(action)) {
                createTimeSlot(request, specialist.getId());
            }
            response.sendRedirect(request.getContextPath() + "/specialist/profile");
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            doGet(request, response);
        }
    }
    
    private void updateProfile(HttpServletRequest request, int specialistId) {
        String specialtyStr = request.getParameter("specialty");
        String feeStr = request.getParameter("fee");
        
        Specialty specialty = Specialty.valueOf(specialtyStr);
        BigDecimal fee = new BigDecimal(feeStr);
        
        Specialist updatedSpecialist = specialistService.updateProfile(specialistId, specialty, fee);
        
        request.getSession().setAttribute("user", updatedSpecialist);
    }
    
    private void createTimeSlot(HttpServletRequest request, int specialistId) {
        String date = request.getParameter("date");
        String startTime = request.getParameter("startTime");
        String endTime = request.getParameter("endTime");
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime startDateTime = LocalDateTime.parse(date + " " + startTime, formatter);
        LocalDateTime endDateTime = LocalDateTime.parse(date + " " + endTime, formatter);
        
        specialistService.createTimeSlot(specialistId, startDateTime, endDateTime);
    }
}