package org.medical.experties.enhanced_medical_tele_experties.controller.generalist.patient;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Patient;
import org.medical.experties.enhanced_medical_tele_experties.service.PatientService;
import org.medical.experties.enhanced_medical_tele_experties.service.ConsultationService;
import org.medical.experties.enhanced_medical_tele_experties.service.ExpertiseService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;
import org.medical.experties.enhanced_medical_tele_experties.util.CSRFUtil;

import java.io.IOException;
import java.util.List;

@WebServlet("/generalist/patients")
public class GeneralistPatientDashboard extends HttpServlet {

    private PatientService patientService;
    private ConsultationService consultationService;
    private ExpertiseService expertiseService;

    @Override
    public void init() throws ServletException {
        ServiceFactory factory = ServiceFactory.getInstance();
        this.patientService = factory.getPatientService();
        this.consultationService = factory.getConsultationService();
        this.expertiseService = factory.getExpertiseService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Patient> waitingPatients = patientService.getPatientsInWaitingQueue();

        request.setAttribute("waitingPatients", waitingPatients);

        String csrfToken = CSRFUtil.generateToken();
        request.getSession().setAttribute("csrfToken", csrfToken);

        request.getRequestDispatcher("/WEB-INF/views/generalist/dashboard.jsp").forward(request, response);
    }
}