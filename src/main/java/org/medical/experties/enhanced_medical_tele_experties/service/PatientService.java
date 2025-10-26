package org.medical.experties.enhanced_medical_tele_experties.service;

import org.medical.experties.enhanced_medical_tele_experties.entity.Patient;
import org.medical.experties.enhanced_medical_tele_experties.entity.VitalSign;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PatientService {

    Optional<Patient> searchPatientBySSN(String socialSecurityNumber);
    
    Patient registerNewPatient(Patient patient, VitalSign vitalSign, int nurseId);
    
    Patient addToWaitingQueue(Patient patient);

    List<Patient> getPatientsInWaitingQueueByRegistrationDate(LocalDate date, int nurseId);

    List<Patient> getPatientsInWaitingQueue();

    Patient addVitalSigns(int patientId, VitalSign vitalSign);
    
    Optional<Patient> findByIdWithRelationships(int patientId);

    Optional<Patient> getPatientWithResourcesById(Integer id);
}