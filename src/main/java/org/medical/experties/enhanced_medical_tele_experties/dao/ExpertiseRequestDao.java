package org.medical.experties.enhanced_medical_tele_experties.dao;

import org.medical.experties.enhanced_medical_tele_experties.entity.ExpertiseRequest;
import org.medical.experties.enhanced_medical_tele_experties.enums.ExpertiseRequestStatus;
import org.medical.experties.enhanced_medical_tele_experties.enums.Priority;

import java.util.List;

public interface ExpertiseRequestDao extends GenericDao<ExpertiseRequest, Integer> {
    
    List<ExpertiseRequest> findBySpecialistId(int specialistId);
    
    List<ExpertiseRequest> findByStatus(ExpertiseRequestStatus status);
    
    List<ExpertiseRequest> findBySpecialistIdAndStatus(int specialistId, ExpertiseRequestStatus status);
    
    List<ExpertiseRequest> findBySpecialistIdAndPriority(int specialistId, Priority priority);
    
    List<ExpertiseRequest> findBySpecialistIdWithRelationships(int specialistId);
    
    List<ExpertiseRequest> findByGeneralistId(int generalistId);
}