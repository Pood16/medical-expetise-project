package org.medical.experties.enhanced_medical_tele_experties.dao;

import org.medical.experties.enhanced_medical_tele_experties.entity.TechnicalProcedure;

import java.util.List;

public interface TechnicalProcedureDao extends GenericDao<TechnicalProcedure, Integer> {
    
    List<TechnicalProcedure> findByConsultationId(int consultationId);
}