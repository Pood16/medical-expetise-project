package org.medical.experties.enhanced_medical_tele_experties.dao;

import org.medical.experties.enhanced_medical_tele_experties.dao.impl.*;

public class DaoFactory {
    
    private static DaoFactory instance;
    
    private final PatientDao patientDao;
    private final UserDao userDao;
    private final SpecialistDao specialistDao;
    private final ConsultationDao consultationDao;
    private final ExpertiseRequestDao expertiseRequestDao;
    private final ExpertiseResponseDao expertiseResponseDao;
    private final TimeSlotDao timeSlotDao;
    private final WaitingQueueDao waitingQueueDao;
    private final VitalSignDao vitalSignDao;
    private final TechnicalProcedureDao technicalProcedureDao;
    
    private DaoFactory() {
        this.patientDao = new PatientDaoImpl();
        this.userDao = new UserDaoImpl();
        this.specialistDao = new SpecialistDaoImpl();
        this.consultationDao = new ConsultationDaoImpl();
        this.expertiseRequestDao = new ExpertiseRequestDaoImpl();
        this.timeSlotDao = new TimeSlotDaoImpl();
        this.waitingQueueDao = new WaitingQueueDaoImpl();
        this.vitalSignDao = new VitalSignDaoImpl();
        this.technicalProcedureDao = new TechnicalProcedureDaoImpl();
        this.expertiseResponseDao = new ExpertiseResponseDaoImpl();
    }
    
    public static synchronized DaoFactory getInstance() {
        if (instance == null) {
            instance = new DaoFactory();
        }
        return instance;
    }
    
    public PatientDao getPatientDao() { return patientDao; }
    public UserDao getUserDao() { return userDao; }
    public SpecialistDao getSpecialistDao() { return specialistDao; }
    public ConsultationDao getConsultationDao() { return consultationDao; }
    public ExpertiseRequestDao getExpertiseRequestDao() { return expertiseRequestDao; }
    public TimeSlotDao getTimeSlotDao() { return timeSlotDao; }
    public WaitingQueueDao getWaitingQueueDao() { return waitingQueueDao; }
    public VitalSignDao getVitalSignDao() { return vitalSignDao; }
    public TechnicalProcedureDao getTechnicalProcedureDao() { return technicalProcedureDao; }
    public ExpertiseResponseDao getExpertiseResponseDao() {
        return expertiseResponseDao;
    }
}