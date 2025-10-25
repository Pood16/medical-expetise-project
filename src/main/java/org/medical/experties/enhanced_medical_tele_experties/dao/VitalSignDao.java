package org.medical.experties.enhanced_medical_tele_experties.dao;

import org.medical.experties.enhanced_medical_tele_experties.entity.VitalSign;

import java.util.List;
import java.util.Optional;

public interface VitalSignDao extends GenericDao<VitalSign, Integer> {
    
    List<VitalSign> findByPatientId(int patientId);
    
    Optional<VitalSign> findLatestByPatientId(int patientId);
}