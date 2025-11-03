package org.medical.experties.enhanced_medical_tele_experties.controller.generalist.consultation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Patient;
import org.medical.experties.enhanced_medical_tele_experties.entity.Generalist;
import org.medical.experties.enhanced_medical_tele_experties.service.ConsultationService;
import org.medical.experties.enhanced_medical_tele_experties.service.PatientService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;
import org.medical.experties.enhanced_medical_tele_experties.util.CSRFUtil;
import org.medical.experties.enhanced_medical_tele_experties.util.SessionUtil;
import java.io.IOException;
import java.util.Optional;
// start consultation
@WebServlet(urlPatterns = {"/generalist/consultation"})
public class GeneralistConsultationServlet extends HttpServlet {

    private ConsultationService consultationService;
    private PatientService patientService;

    @Override
    public void init(){
        ServiceFactory factory = ServiceFactory.getInstance();
        this.consultationService = factory.getConsultationService();
        this.patientService = factory.getPatientService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String patientIdParam = request.getParameter("patientId");
        if (patientIdParam == null) {
            request.getSession().setAttribute("error", "Patient ID is required");
            response.sendRedirect(request.getContextPath() + "/generalist/dashboard");
            return;
        }

        try {
            int patientId = Integer.parseInt(patientIdParam);
            Optional<Patient> patientOpt = patientService.findByIdWithRelationships(patientId);
            if(patientOpt.isEmpty()){
                request.getSession().setAttribute("error", "Patient not found");
                response.sendRedirect(request.getContextPath() + "/generalist/dashboard");
                return;
            }
            request.setAttribute("patient", patientOpt.get());
            request.getRequestDispatcher("/WEB-INF/views/generalist/start-consultation.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            request.getSession().setAttribute("error", "Invalid patient ID");
            response.sendRedirect(request.getContextPath() + "/generalist/dashboard");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        if (!CSRFUtil.validateToken(request)) {
            request.getSession().setAttribute("error", "Invalid request");
            response.sendRedirect(request.getContextPath() + "/generalist/dashboard");
            return;
        }

        try {
            int patientId = Integer.parseInt(request.getParameter("patientId"));
            String purpose = request.getParameter("purpose");
            String observations = request.getParameter("observations");
//            Generalist generalist = (Generalist) SessionUtil.getCurrentUser(request);
            Generalist generalist = SessionUtil.getLoggedInGeneralist(request);
            consultationService.createConsultation(patientId, generalist.getId(), purpose, observations);
            request.getSession().setAttribute("success", "Consultation started successfully");
            response.sendRedirect(request.getContextPath() + "/generalist/consultations");
        } catch (Exception e) {
            request.getSession().setAttribute("error", "Error creating consultation: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/generalist/dashboard");
        }


    }
}