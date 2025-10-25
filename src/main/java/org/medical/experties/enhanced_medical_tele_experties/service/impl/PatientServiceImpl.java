package org.medical.experties.enhanced_medical_tele_experties.service.impl;

import org.medical.experties.enhanced_medical_tele_experties.dao.DaoFactory;
import org.medical.experties.enhanced_medical_tele_experties.dao.PatientDao;
import org.medical.experties.enhanced_medical_tele_experties.dao.UserDao;
import org.medical.experties.enhanced_medical_tele_experties.dao.VitalSignDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.Nurse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Patient;
import org.medical.experties.enhanced_medical_tele_experties.entity.VitalSign;
import org.medical.experties.enhanced_medical_tele_experties.service.PatientService;
import org.medical.experties.enhanced_medical_tele_experties.service.WaitingQueueService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class PatientServiceImpl implements PatientService {
    
    private final PatientDao patientDao;
    private final VitalSignDao vitalSignDao;
    private final UserDao userDao;
    private final WaitingQueueService waitingQueueService;
    
    public PatientServiceImpl() {
        DaoFactory factory = DaoFactory.getInstance();
        this.patientDao = factory.getPatientDao();
        this.vitalSignDao = factory.getVitalSignDao();
        this.userDao = factory.getUserDao();
        this.waitingQueueService = new WaitingQueueServiceImpl();
    }
    
    @Override
    public Optional<Patient> searchPatientBySSN(String socialSecurityNumber) {
        return patientDao.findBySocialSecurityNumber(socialSecurityNumber);
    }
    
    @Override
    public Patient registerNewPatient(Patient patient, VitalSign vitalSign, int nurseId) {
        // Set nurse who registered the patient
        Optional<Nurse> nurse = userDao.findById(nurseId).map(u -> (Nurse) u);
        if (nurse.isPresent()) {
            patient.setRegisteredBy(nurse.get());
        }
        
        // Save patient
        Patient savedPatient = patientDao.save(patient);
        
        // Add vital signs
        vitalSign.setPatient(savedPatient);
        vitalSignDao.save(vitalSign);
        
        // Add to waiting queue
        waitingQueueService.addPatientToQueue(savedPatient.getId());
        
        return savedPatient;
    }
    
    @Override
    public Patient addToWaitingQueue(Patient patient) {
        waitingQueueService.addPatientToQueue(patient.getId());
        patient.setInWaitingQueue(true);
        return patientDao.update(patient);
    }
    
    @Override
    public List<Patient> getPatientsByRegistrationDate(LocalDate date) {
        return patientDao.findByRegistrationDate(date);
    }
    
    @Override
    public List<Patient> getPatientsInWaitingQueue() {
        return patientDao.findInWaitingQueue();
    }
    
    @Override
    public Patient addVitalSigns(int patientId, VitalSign vitalSign) {
        Optional<Patient> patientOpt = patientDao.findById(patientId);
        if (patientOpt.isPresent()) {
            vitalSign.setPatient(patientOpt.get());
            vitalSignDao.save(vitalSign);
            return patientOpt.get();
        }
        throw new IllegalArgumentException("Patient not found with id: " + patientId);
    }
}