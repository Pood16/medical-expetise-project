package org.medical.experties.enhanced_medical_tele_experties.controller.nurse;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.VitalSign;
import org.medical.experties.enhanced_medical_tele_experties.service.PatientService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;
import org.medical.experties.enhanced_medical_tele_experties.util.CSRFUtil;

import java.io.IOException;
import java.time.LocalDateTime;

@WebServlet("/nurse/vital-signs")
public class NurseVitalSignsServlet extends HttpServlet {
    
    private PatientService patientService;
    
    @Override
    public void init() throws ServletException {
        this.patientService = ServiceFactory.getInstance().getPatientService();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        if (!CSRFUtil.validateToken(request, request.getSession())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Invalid CSRF token");
            return;
        }
        
        try {
            int patientId = Integer.parseInt(request.getParameter("patientId"));
            
            VitalSign vitalSign = new VitalSign();
            vitalSign.setBloodPressure(request.getParameter("bloodPressure"));
            vitalSign.setHeartRate(parseInteger(request.getParameter("heartRate")));
            vitalSign.setTemperature(parseDouble(request.getParameter("temperature")));
            vitalSign.setRespiratoryRate(parseInteger(request.getParameter("respiratoryRate")));

            vitalSign.setRecordedAt(LocalDateTime.now());
            
            patientService.addVitalSigns(patientId, vitalSign);
            
            request.getSession().setAttribute("success", "Vital signs added successfully!");
            response.sendRedirect(request.getContextPath() + "/nurse/dashboard");
            
        } catch (Exception e) {
            request.getSession().setAttribute("error", "Error adding vital signs: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/nurse/dashboard");
        }
    }
    
    private Integer parseInteger(String value) {
        return (value != null && !value.trim().isEmpty()) ? Integer.parseInt(value.trim()) : null;
    }
    
    private Double parseDouble(String value) {
        return (value != null && !value.trim().isEmpty()) ? Double.parseDouble(value.trim()) : null;
    }
}