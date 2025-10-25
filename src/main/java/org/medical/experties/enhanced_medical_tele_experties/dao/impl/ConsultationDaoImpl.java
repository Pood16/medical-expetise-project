package org.medical.experties.enhanced_medical_tele_experties.dao.impl;

import jakarta.persistence.EntityManager;
import org.medical.experties.enhanced_medical_tele_experties.dao.ConsultationDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.Consultation;
import org.medical.experties.enhanced_medical_tele_experties.enums.ConsultationStatus;

import java.util.List;

public class ConsultationDaoImpl extends GenericDaoImpl<Consultation, Integer> implements ConsultationDao {
    
    public ConsultationDaoImpl() {
        super(Consultation.class);
    }
    
    @Override
    public List<Consultation> findByPatientId(int patientId) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT c FROM Consultation c WHERE c.patient.id = :patientId ORDER BY c.consultationDate DESC", Consultation.class)
                .setParameter("patientId", patientId)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<Consultation> findByGeneralistId(int generalistId) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT c FROM Consultation c WHERE c.generalist.id = :generalistId ORDER BY c.consultationDate DESC", Consultation.class)
                .setParameter("generalistId", generalistId)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<Consultation> findByStatus(ConsultationStatus status) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT c FROM Consultation c WHERE c.status = :status", Consultation.class)
                .setParameter("status", status)
                .getResultList();
        } finally {
            em.close();
        }
    }
}