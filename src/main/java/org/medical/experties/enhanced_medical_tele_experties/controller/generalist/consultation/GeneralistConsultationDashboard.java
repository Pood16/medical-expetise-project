package org.medical.experties.enhanced_medical_tele_experties.controller.generalist.consultation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.medical.experties.enhanced_medical_tele_experties.entity.Consultation;
import org.medical.experties.enhanced_medical_tele_experties.service.ConsultationService;
import org.medical.experties.enhanced_medical_tele_experties.service.ExpertiseService;
import org.medical.experties.enhanced_medical_tele_experties.service.PatientService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;
import org.medical.experties.enhanced_medical_tele_experties.util.SessionUtil;
import java.io.IOException;
import java.util.List;
//consultation list
@WebServlet("/generalist/consultations")
public class GeneralistConsultationDashboard extends HttpServlet {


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
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{
        HttpSession session = request.getSession(false);
        Integer generalistId = SessionUtil.getCurrentUserId(request);
        List<Consultation> consultations = consultationService.getConsultationsByGeneralistWithRelationships(generalistId);
        request.setAttribute("consultations", consultations);
        request.getRequestDispatcher("/WEB-INF/views/generalist/consultations.jsp").forward(request, response);
    }
}
