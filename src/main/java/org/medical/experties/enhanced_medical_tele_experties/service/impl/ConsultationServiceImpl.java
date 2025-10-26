package org.medical.experties.enhanced_medical_tele_experties.service.impl;

import org.medical.experties.enhanced_medical_tele_experties.dao.*;
import org.medical.experties.enhanced_medical_tele_experties.entity.*;
import org.medical.experties.enhanced_medical_tele_experties.enums.ConsultationStatus;
import org.medical.experties.enhanced_medical_tele_experties.enums.ProcedureType;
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
    private final WaitingQueueDao waitingQueue;
    
    public ConsultationServiceImpl() {
        DaoFactory factory = DaoFactory.getInstance();
        this.consultationDao = factory.getConsultationDao();
        this.patientDao = factory.getPatientDao();
        this.userDao = factory.getUserDao();
        this.procedureDao = factory.getTechnicalProcedureDao();
        this.waitingQueue = factory.getWaitingQueueDao();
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
            Optional<WaitingQueue> waitingQueue1 = waitingQueue.findByPatientId(patientId);
            if(waitingQueue1.isPresent()){
                waitingQueue.delete(waitingQueue1.get());
            }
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
            consultation.setStatus(ConsultationStatus.TERMINATED);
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
    
    @Override
    public List<Consultation> getConsultationsByGeneralistWithRelationships(int generalistId) {
        return consultationDao.findByGeneralistIdWithRelationships(generalistId);
    }
    
    @Override
    public Optional<Consultation> getConsultationByIdWithRelationships(int consultationId) {
        return consultationDao.findByIdWithRelationships(consultationId);
    }
    
    @Override
    public Consultation completeConsultationWithProcedures(int consultationId, String diagnostic, String treatment, List<String> procedureTypes) {
        Optional<Consultation> consultationOpt = consultationDao.findById(consultationId);
        if (consultationOpt.isPresent()) {
            Consultation consultation = consultationOpt.get();
            consultation.setDiagnostic(diagnostic);
            consultation.setTreatment(treatment);
            consultation.setStatus(ConsultationStatus.TERMINATED);

            if (procedureTypes != null && !procedureTypes.isEmpty()) {
                for (String procedureTypeStr : procedureTypes) {
                    try {
                        ProcedureType procedureType = ProcedureType.valueOf(procedureTypeStr);
                        TechnicalProcedure procedure = new TechnicalProcedure(procedureType, consultation);
                        procedureDao.save(procedure);
                    } catch (IllegalArgumentException e) {
                        System.err.println("procedure type not valid");
                    }
                }
            }
            
            return consultationDao.update(consultation);
        }
        throw new IllegalArgumentException("Consultation not found with id: " + consultationId);
    }
    
    @Override
    public Consultation updateConsultationStatus(int consultationId, ConsultationStatus status) {
        Optional<Consultation> consultationOpt = consultationDao.findById(consultationId);
        if (consultationOpt.isPresent()) {
            Consultation consultation = consultationOpt.get();
            consultation.setStatus(status);
            return consultationDao.update(consultation);
        }
        throw new IllegalArgumentException("Consultation not found with id: " + consultationId);
    }
}