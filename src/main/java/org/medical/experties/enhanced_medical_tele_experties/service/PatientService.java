package org.medical.experties.enhanced_medical_tele_experties.service;

import org.medical.experties.enhanced_medical_tele_experties.entity.Patient;
import org.medical.experties.enhanced_medical_tele_experties.entity.VitalSign;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PatientService {
    
    // US1: Patient Admission
    Optional<Patient> searchPatientBySSN(String socialSecurityNumber);
    
    Patient registerNewPatient(Patient patient, VitalSign vitalSign, int nurseId);
    
    Patient addToWaitingQueue(Patient patient);
    
    // US2: View Registered Patients  
    List<Patient> getPatientsByRegistrationDate(LocalDate date);
    
    List<Patient> getPatientsInWaitingQueue();
    
    Patient addVitalSigns(int patientId, VitalSign vitalSign);
}