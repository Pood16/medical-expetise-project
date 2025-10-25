package org.medical.experties.enhanced_medical_tele_experties.service;

import org.medical.experties.enhanced_medical_tele_experties.service.impl.*;

public class ServiceFactory {
    
    private static ServiceFactory instance;
    
    private final AuthenticationService authenticationService;
    private final PatientService patientService;
    private final ConsultationService consultationService;
    private final ExpertiseService expertiseService;
    private final SpecialistService specialistService;
    private final WaitingQueueService waitingQueueService;
    
    private ServiceFactory() {
        this.authenticationService = new AuthenticationServiceImpl();
        this.patientService = new PatientServiceImpl();
        this.consultationService = new ConsultationServiceImpl();
        this.expertiseService = new ExpertiseServiceImpl();
        this.specialistService = new SpecialistServiceImpl();
        this.waitingQueueService = new WaitingQueueServiceImpl();
    }
    
    public static synchronized ServiceFactory getInstance() {
        if (instance == null) {
            instance = new ServiceFactory();
        }
        return instance;
    }
    
    public AuthenticationService getAuthenticationService() { return authenticationService; }
    public PatientService getPatientService() { return patientService; }
    public ConsultationService getConsultationService() { return consultationService; }
    public ExpertiseService getExpertiseService() { return expertiseService; }
    public SpecialistService getSpecialistService() { return specialistService; }
    public WaitingQueueService getWaitingQueueService() { return waitingQueueService; }
}