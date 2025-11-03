package org.medical.experties.enhanced_medical_tele_experties.dao.impl;

import jakarta.persistence.EntityManager;
import org.medical.experties.enhanced_medical_tele_experties.dao.ExpertiseRequestDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.ExpertiseRequest;
import org.medical.experties.enhanced_medical_tele_experties.enums.ExpertiseRequestStatus;
import org.medical.experties.enhanced_medical_tele_experties.enums.Priority;

import java.util.List;
import java.util.Optional;

public class ExpertiseRequestDaoImpl extends GenericDaoImpl<ExpertiseRequest, Integer> implements ExpertiseRequestDao {
    
    public ExpertiseRequestDaoImpl() {
        super(ExpertiseRequest.class);
    }

    @Override
    public ExpertiseRequest findRequestByIdWithRelationships(int requestId){
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                            "SELECT er FROM ExpertiseRequest er " +
                                    "LEFT JOIN FETCH er.consultation c " +
                                    "LEFT JOIN FETCH c.patient p " +
                                    "LEFT JOIN FETCH c.generalist g " +
                                    "LEFT JOIN FETCH er.timeSlot ts " +
                                    "LEFT JOIN FETCH er.response resp " +
                                    "WHERE er.id = :requestId", ExpertiseRequest.class)
                    .setParameter("requestId", requestId)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<ExpertiseRequest> findBySpecialistId(int specialistId) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT er FROM ExpertiseRequest er WHERE er.specialist.id = :specialistId ORDER BY er.createdAt DESC", ExpertiseRequest.class)
                .setParameter("specialistId", specialistId)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<ExpertiseRequest> findByStatus(ExpertiseRequestStatus status) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT er FROM ExpertiseRequest er WHERE er.status = :status", ExpertiseRequest.class)
                .setParameter("status", status)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<ExpertiseRequest> findBySpecialistIdAndStatus(int specialistId, ExpertiseRequestStatus status) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT er FROM ExpertiseRequest er WHERE er.specialist.id = :specialistId AND er.status = :status ORDER BY er.priority DESC, er.createdAt ASC", ExpertiseRequest.class)
                .setParameter("specialistId", specialistId)
                .setParameter("status", status)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<ExpertiseRequest> findBySpecialistIdAndPriority(int specialistId, Priority priority) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT er FROM ExpertiseRequest er WHERE er.specialist.id = :specialistId AND er.priority = :priority ORDER BY er.createdAt ASC", ExpertiseRequest.class)
                .setParameter("specialistId", specialistId)
                .setParameter("priority", priority)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<ExpertiseRequest> findBySpecialistIdWithRelationships(int specialistId) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT er FROM ExpertiseRequest er " +
                "LEFT JOIN FETCH er.consultation c " +
                "LEFT JOIN FETCH c.patient p " +
                "LEFT JOIN FETCH c.generalist g " +
                "LEFT JOIN FETCH er.timeSlot ts " +
                "LEFT JOIN FETCH er.response resp " +
                "WHERE er.specialist.id = :specialistId " +
                "ORDER BY er.priority DESC, er.createdAt ASC", ExpertiseRequest.class)
                .setParameter("specialistId", specialistId)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<ExpertiseRequest> findByGeneralistId(int generalistId) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT er FROM ExpertiseRequest er " +
                "LEFT JOIN FETCH er.consultation c " +
                "LEFT JOIN FETCH c.patient p " +
                "LEFT JOIN FETCH er.specialist s " +
                "LEFT JOIN FETCH er.timeSlot ts " +
                "LEFT JOIN FETCH er.response resp " +
                "WHERE c.generalist.id = :generalistId " +
                "ORDER BY er.createdAt DESC", ExpertiseRequest.class)
                .setParameter("generalistId", generalistId)
                .getResultList();
        } finally {
            em.close();
        }
    }
}