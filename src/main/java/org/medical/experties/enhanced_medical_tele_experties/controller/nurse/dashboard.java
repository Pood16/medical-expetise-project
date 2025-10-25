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
import org.medical.experties.enhanced_medical_tele_experties.util.SessionUtil;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/nurse/dashboard")
public class dashboard extends HttpServlet {
    private PatientService patientService;
    @Override
    public void init() throws ServletException {
        this.patientService = ServiceFactory.getInstance().getPatientService();
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        List<Patient> todayPatients = patientService.getPatientsInWaitingQueueByRegistrationDate(LocalDate.now(), SessionUtil.getCurrentUserId(request));
        request.setAttribute("patients", todayPatients);
        String csrfToken = CSRFUtil.generateToken();
        request.getSession().setAttribute("csrfToken", csrfToken);
        request.getRequestDispatcher("/WEB-INF/views/nurse/dashboard.jsp").forward(request, response);
    }
}