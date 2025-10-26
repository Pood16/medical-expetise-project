package org.medical.experties.enhanced_medical_tele_experties.dao;

import org.medical.experties.enhanced_medical_tele_experties.entity.Patient;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PatientDao extends GenericDao<Patient, Integer> {
    
    Optional<Patient> findBySocialSecurityNumber(String ssn);
    
    List<Patient> findByRegistrationDate(LocalDate date);

    List<Patient> findByNurseId(int nurseId);
    
    List<Patient> findPatientsInWaitingQueueWithLatesVitalSigns();
    
    Optional<Patient> findByIdWithRelationships(Integer id);
}