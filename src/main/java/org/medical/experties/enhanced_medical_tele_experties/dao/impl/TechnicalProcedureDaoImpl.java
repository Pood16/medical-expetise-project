package org.medical.experties.enhanced_medical_tele_experties.dao.impl;

import jakarta.persistence.EntityManager;
import org.medical.experties.enhanced_medical_tele_experties.dao.TechnicalProcedureDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.TechnicalProcedure;

import java.util.List;

public class TechnicalProcedureDaoImpl extends GenericDaoImpl<TechnicalProcedure, Integer> implements TechnicalProcedureDao {
    
    public TechnicalProcedureDaoImpl() {
        super(TechnicalProcedure.class);
    }
    
    @Override
    public List<TechnicalProcedure> findByConsultationId(int consultationId) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT tp FROM TechnicalProcedure tp WHERE tp.consultation.id = :consultationId ORDER BY tp.performedAt", TechnicalProcedure.class)
                .setParameter("consultationId", consultationId)
                .getResultList();
        } finally {
            em.close();
        }
    }
}