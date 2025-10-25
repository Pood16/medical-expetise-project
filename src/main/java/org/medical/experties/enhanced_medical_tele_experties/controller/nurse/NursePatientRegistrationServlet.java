package org.medical.experties.enhanced_medical_tele_experties.controller.nurse;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Patient;
import org.medical.experties.enhanced_medical_tele_experties.entity.VitalSign;
import org.medical.experties.enhanced_medical_tele_experties.enums.Gender;
import org.medical.experties.enhanced_medical_tele_experties.service.PatientService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;
import org.medical.experties.enhanced_medical_tele_experties.util.CSRFUtil;
import org.medical.experties.enhanced_medical_tele_experties.util.SessionUtil;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

@WebServlet("/nurse/create-patient")
public class NursePatientRegistrationServlet extends HttpServlet {
    
    private PatientService patientService;
    
    @Override
    public void init() throws ServletException {
        this.patientService = ServiceFactory.getInstance().getPatientService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/nurse/dashboard");
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        if (!CSRFUtil.validateToken(request, request.getSession())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Invalid CSRF token");
            return;
        }
        
        try {
            Patient patient = new Patient();
            patient.setFirstName(request.getParameter("firstName"));
            patient.setLastName(request.getParameter("lastName"));
            patient.setSocialSecurityNumber(request.getParameter("socialSecurityNumber"));
            patient.setPhone(request.getParameter("phoneNumber"));
            patient.setAddress(request.getParameter("address"));
            patient.setHealthInsurance(request.getParameter("healthInsurance"));
            patient.setAllergies(request.getParameter("allergies"));
            patient.setMedicalHistory(request.getParameter("medicalHistory"));
            patient.setCurrentTreatment(request.getParameter("currentTreatment"));
            int age = parseInteger(request.getParameter("age"));
            patient.setBirthDate(LocalDate.now().minusYears(age));
            String genderParam = request.getParameter("gender");
            if (genderParam != null && !genderParam.trim().isEmpty()) {
                patient.setGender(Gender.valueOf(genderParam.toUpperCase()));
            }
            VitalSign vitalSign = new VitalSign();
            vitalSign.setBloodPressure(request.getParameter("bloodPressure"));
            vitalSign.setHeartRate(parseInteger(request.getParameter("heartRate")));
            vitalSign.setTemperature(parseDouble(request.getParameter("temperature")));
            vitalSign.setRespiratoryRate(parseInteger(request.getParameter("respiratoryRate")));
            vitalSign.setRecordedAt(LocalDateTime.now());

            Integer nurseId = SessionUtil.getCurrentUserId(request);

            Patient registeredPatient = patientService.registerNewPatient(patient, vitalSign, nurseId);
            
            request.getSession().setAttribute("success", "Patient registered successfully! Patient ID: " + registeredPatient.getId());
            response.sendRedirect(request.getContextPath() + "/nurse/dashboard");
            
        } catch (Exception e) {
            request.getSession().setAttribute("error", "Error registering patient: " + e.getMessage());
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