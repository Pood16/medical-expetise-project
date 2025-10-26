package org.medical.experties.enhanced_medical_tele_experties.dao.impl;

import jakarta.persistence.EntityManager;
import org.medical.experties.enhanced_medical_tele_experties.dao.ConsultationDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.Consultation;
import org.medical.experties.enhanced_medical_tele_experties.enums.ConsultationStatus;

import java.util.List;
import java.util.Optional;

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
    
    @Override
    public List<Consultation> findByGeneralistIdWithRelationships(int generalistId) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT DISTINCT c FROM Consultation c " +
                "LEFT JOIN FETCH c.patient " +
                "LEFT JOIN FETCH c.generalist " +
                "LEFT JOIN FETCH c.technicalProcedures " +
                "LEFT JOIN FETCH c.expertiseRequest er " +
                "LEFT JOIN FETCH er.specialist " +
                "WHERE c.generalist.id = :generalistId " +
                "ORDER BY c.consultationDate DESC", Consultation.class)
                .setParameter("generalistId", generalistId)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public Optional<Consultation> findByIdWithRelationships(int consultationId) {
        EntityManager em = getEntityManager();
        try {
            List<Consultation> consultations = em.createQuery(
                            "SELECT DISTINCT c FROM Consultation c " +
                                    "INNER JOIN FETCH c.patient " +
                                    "INNER JOIN FETCH c.generalist " +
                                    "LEFT JOIN FETCH c.technicalProcedures " +
                                    "LEFT JOIN FETCH c.expertiseRequest er " +
                                    "LEFT JOIN FETCH er.specialist " +
                                    "WHERE c.id = :consultationId", Consultation.class)
                    .setParameter("consultationId", consultationId)
                    .getResultList();
            return consultations.isEmpty() ? Optional.empty() : Optional.of(consultations.get(0));
        } finally {
            em.close();
        }
    }
}