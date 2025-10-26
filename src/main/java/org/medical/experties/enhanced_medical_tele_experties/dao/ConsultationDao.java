package org.medical.experties.enhanced_medical_tele_experties.dao;

import org.medical.experties.enhanced_medical_tele_experties.entity.Consultation;
import org.medical.experties.enhanced_medical_tele_experties.enums.ConsultationStatus;

import java.util.List;
import java.util.Optional;

public interface ConsultationDao extends GenericDao<Consultation, Integer> {
    
    List<Consultation> findByPatientId(int patientId);
    
    List<Consultation> findByGeneralistId(int generalistId);
    
    List<Consultation> findByStatus(ConsultationStatus status);
    
    List<Consultation> findByGeneralistIdWithRelationships(int generalistId);
    
    Optional<Consultation> findByIdWithRelationships(int consultationId);
}