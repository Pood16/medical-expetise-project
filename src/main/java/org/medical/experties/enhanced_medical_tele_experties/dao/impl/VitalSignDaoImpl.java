package org.medical.experties.enhanced_medical_tele_experties.dao.impl;

import jakarta.persistence.EntityManager;
import org.medical.experties.enhanced_medical_tele_experties.dao.VitalSignDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.VitalSign;

import java.util.List;
import java.util.Optional;

public class VitalSignDaoImpl extends GenericDaoImpl<VitalSign, Integer> implements VitalSignDao {
    
    public VitalSignDaoImpl() {
        super(VitalSign.class);
    }
    
    @Override
    public List<VitalSign> findByPatientId(int patientId) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT vs FROM VitalSign vs WHERE vs.patient.id = :patientId ORDER BY vs.recordedAt DESC", VitalSign.class)
                .setParameter("patientId", patientId)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public Optional<VitalSign> findLatestByPatientId(int patientId) {
        EntityManager em = getEntityManager();
        try {
            List<VitalSign> vitalSigns = em.createQuery(
                "SELECT vs FROM VitalSign vs WHERE vs.patient.id = :patientId ORDER BY vs.recordedAt DESC", VitalSign.class)
                .setParameter("patientId", patientId)
                .setMaxResults(1)
                .getResultList();
            return vitalSigns.isEmpty() ? Optional.empty() : Optional.of(vitalSigns.get(0));
        } finally {
            em.close();
        }
    }
}