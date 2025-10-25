package org.medical.experties.enhanced_medical_tele_experties.controller.nurse;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Patient;
import org.medical.experties.enhanced_medical_tele_experties.service.PatientService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;
import org.medical.experties.enhanced_medical_tele_experties.util.CSRFUtil;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/nurse/patient-search")
public class NursePatientSearchServlet extends HttpServlet {
    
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
        
        String ssn = request.getParameter("ssn");
        if (ssn == null || ssn.trim().isEmpty()) {
            request.setAttribute("error", "Social Security Number is required");
            doGet(request, response);
            return;
        }
        
        Optional<Patient> patientOpt = patientService.searchPatientBySSN(ssn.trim());
        
        if (patientOpt.isPresent()) {
            request.setAttribute("patient", patientOpt.get());
            request.getRequestDispatcher("/WEB-INF/views/nurse/patient-vital-signs.jsp").forward(request, response);
        } else {
            request.getSession().setAttribute("error", "Patient with SSN " + ssn.trim() + " not found. You can create a new patient.");
            response.sendRedirect(request.getContextPath() + "/nurse/dashboard");
        }
    }
}