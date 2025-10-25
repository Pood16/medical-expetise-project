package org.medical.experties.enhanced_medical_tele_experties.service.impl;

import org.medical.experties.enhanced_medical_tele_experties.dao.ConsultationDao;
import org.medical.experties.enhanced_medical_tele_experties.dao.DaoFactory;
import org.medical.experties.enhanced_medical_tele_experties.dao.PatientDao;
import org.medical.experties.enhanced_medical_tele_experties.dao.TechnicalProcedureDao;
import org.medical.experties.enhanced_medical_tele_experties.dao.UserDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.Consultation;
import org.medical.experties.enhanced_medical_tele_experties.entity.Generalist;
import org.medical.experties.enhanced_medical_tele_experties.entity.Patient;
import org.medical.experties.enhanced_medical_tele_experties.entity.TechnicalProcedure;
import org.medical.experties.enhanced_medical_tele_experties.enums.ConsultationStatus;
import org.medical.experties.enhanced_medical_tele_experties.service.ConsultationService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class ConsultationServiceImpl implements ConsultationService {
    
    private final ConsultationDao consultationDao;
    private final PatientDao patientDao;
    private final UserDao userDao;
    private final TechnicalProcedureDao procedureDao;
    
    public ConsultationServiceImpl() {
        DaoFactory factory = DaoFactory.getInstance();
        this.consultationDao = factory.getConsultationDao();
        this.patientDao = factory.getPatientDao();
        this.userDao = factory.getUserDao();
        this.procedureDao = factory.getTechnicalProcedureDao();
    }
    
    @Override
    public Consultation createConsultation(int patientId, int generalistId, String reason, String observations) {
        Optional<Patient> patient = patientDao.findById(patientId);
        Optional<Generalist> generalist = userDao.findById(generalistId).map(u -> (Generalist) u);
        
        if (patient.isPresent() && generalist.isPresent()) {
            Consultation consultation = new Consultation();
            consultation.setPatient(patient.get());
            consultation.setGeneralist(generalist.get());
            consultation.setReason(reason);
            consultation.setObservations(observations);
            consultation.setConsultationDate(LocalDateTime.now());
            consultation.setStatus(ConsultationStatus.PENDING);
            consultation.setCost(new BigDecimal("150.00"));
            
            return consultationDao.save(consultation);
        }
        throw new IllegalArgumentException("Patient or Generalist not found");
    }
    
    @Override
    public Consultation updateConsultation(int consultationId, String observations, String diagnostic, String treatment) {
        Optional<Consultation> consultationOpt = consultationDao.findById(consultationId);
        if (consultationOpt.isPresent()) {
            Consultation consultation = consultationOpt.get();
            consultation.setObservations(observations);
            consultation.setDiagnostic(diagnostic);
            consultation.setTreatment(treatment);
            return consultationDao.update(consultation);
        }
        throw new IllegalArgumentException("Consultation not found with id: " + consultationId);
    }
    
    @Override
    public Consultation completeConsultation(int consultationId, String diagnostic, String treatment) {
        Optional<Consultation> consultationOpt = consultationDao.findById(consultationId);
        if (consultationOpt.isPresent()) {
            Consultation consultation = consultationOpt.get();
            consultation.setDiagnostic(diagnostic);
            consultation.setTreatment(treatment);
            consultation.setStatus(ConsultationStatus.COMPLETED);
            return consultationDao.update(consultation);
        }
        throw new IllegalArgumentException("Consultation not found with id: " + consultationId);
    }
    
    @Override
    public BigDecimal calculateTotalCost(int consultationId) {
        Optional<Consultation> consultationOpt = consultationDao.findById(consultationId);
        if (consultationOpt.isPresent()) {
            return consultationOpt.get().getTotalCost();
        }
        return BigDecimal.ZERO;
    }
    
    @Override
    public Consultation addTechnicalProcedure(int consultationId, TechnicalProcedure procedure) {
        Optional<Consultation> consultationOpt = consultationDao.findById(consultationId);
        if (consultationOpt.isPresent()) {
            procedure.setConsultation(consultationOpt.get());
            procedureDao.save(procedure);
            return consultationOpt.get();
        }
        throw new IllegalArgumentException("Consultation not found with id: " + consultationId);
    }
    
    @Override
    public List<Consultation> getConsultationsByGeneralist(int generalistId) {
        return consultationDao.findByGeneralistId(generalistId);
    }
    
    @Override
    public List<Consultation> getConsultationsByStatus(ConsultationStatus status) {
        return consultationDao.findByStatus(status);
    }
}