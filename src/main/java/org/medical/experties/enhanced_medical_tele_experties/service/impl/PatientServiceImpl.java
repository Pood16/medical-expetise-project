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

        Optional<Nurse> nurse = userDao.findById(nurseId).map(u -> (Nurse) u);
        if (nurse.isPresent()) {
            patient.setRegisteredBy(nurse.get());
        }

        Patient savedPatient = patientDao.save(patient);

        vitalSign.setPatient(savedPatient);
        vitalSignDao.save(vitalSign);

        addToWaitingQueue(savedPatient);
        
        return savedPatient;
    }
    
    @Override
    public Patient addToWaitingQueue(Patient patient) {
        waitingQueueService.addPatientToQueue(patient.getId());
        return patient;
    }
    
    @Override
    public List<Patient> getPatientsInWaitingQueueByRegistrationDate(LocalDate date, int nurseId) {
        return patientDao.findByRegistrationDate(date)
                .stream()
                .filter(p->p.getRegisteredBy().getId() == nurseId)
                .filter(p->p.getInWaitingQueue())
                .toList();
    }

   @Override
   public List<Patient> getPatientsInWaitingQueue(){
        return patientDao.findPatientsInWaitingQueueWithLatesVitalSigns();
   }
    

    @Override
    public Patient addVitalSigns(int patientId, VitalSign vitalSign) {
        Optional<Patient> patientOpt = patientDao.findById(patientId);
        if (patientOpt.isPresent()) {
            Patient patient = patientOpt.get();
            vitalSign.setPatient(patient);
            vitalSignDao.save(vitalSign);
            addToWaitingQueue(patient);
            return patient;
        }
        throw new IllegalArgumentException("Patient not found with id: " + patientId);
    }
    
    @Override
    public Optional<Patient> findByIdWithRelationships(int patientId) {
        return patientDao.findByIdWithRelationships(patientId);
    }

    @Override
    public Optional<Patient> getPatientWithResourcesById(Integer id){
        return patientDao.findByIdWithRelationships(id);
    }
}