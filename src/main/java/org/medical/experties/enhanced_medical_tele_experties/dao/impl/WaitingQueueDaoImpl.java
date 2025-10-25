package org.medical.experties.enhanced_medical_tele_experties.dao.impl;

import jakarta.persistence.EntityManager;
import org.medical.experties.enhanced_medical_tele_experties.dao.WaitingQueueDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.WaitingQueue;
import org.medical.experties.enhanced_medical_tele_experties.enums.QueueStatus;

import java.util.List;
import java.util.Optional;

public class WaitingQueueDaoImpl extends GenericDaoImpl<WaitingQueue, Integer> implements WaitingQueueDao {
    
    public WaitingQueueDaoImpl() {
        super(WaitingQueue.class);
    }
    
    @Override
    public List<WaitingQueue> findByStatus(QueueStatus status) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT wq FROM WaitingQueue wq WHERE wq.status = :status ORDER BY wq.queueNumber", WaitingQueue.class)
                .setParameter("status", status)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public Optional<WaitingQueue> findByPatientId(int patientId) {
        EntityManager em = getEntityManager();
        try {
            List<WaitingQueue> queues = em.createQuery(
                "SELECT wq FROM WaitingQueue wq WHERE wq.patient.id = :patientId AND wq.status = :status", WaitingQueue.class)
                .setParameter("patientId", patientId)
                .setParameter("status", QueueStatus.WAITING)
                .getResultList();
            return queues.isEmpty() ? Optional.empty() : Optional.of(queues.get(0));
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<WaitingQueue> findWaitingQueueOrderByQueueNumber() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT wq FROM WaitingQueue wq WHERE wq.status = :status ORDER BY wq.queueNumber", WaitingQueue.class)
                .setParameter("status", QueueStatus.WAITING)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public int getNextQueueNumber() {
        EntityManager em = getEntityManager();
        try {
            Integer maxNumber = em.createQuery(
                "SELECT MAX(wq.queueNumber) FROM WaitingQueue wq WHERE wq.status = :status", Integer.class)
                .setParameter("status", QueueStatus.WAITING)
                .getSingleResult();
            return maxNumber == null ? 1 : maxNumber + 1;
        } finally {
            em.close();
        }
    }
}