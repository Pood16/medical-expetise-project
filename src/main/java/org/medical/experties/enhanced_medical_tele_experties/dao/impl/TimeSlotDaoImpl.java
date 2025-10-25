package org.medical.experties.enhanced_medical_tele_experties.dao.impl;

import jakarta.persistence.EntityManager;
import org.medical.experties.enhanced_medical_tele_experties.dao.TimeSlotDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.TimeSlot;
import org.medical.experties.enhanced_medical_tele_experties.enums.TimeSlotStatus;

import java.time.LocalDateTime;
import java.util.List;

public class TimeSlotDaoImpl extends GenericDaoImpl<TimeSlot, Integer> implements TimeSlotDao {
    
    public TimeSlotDaoImpl() {
        super(TimeSlot.class);
    }
    
    @Override
    public List<TimeSlot> findBySpecialistId(int specialistId) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT ts FROM TimeSlot ts WHERE ts.specialist.id = :specialistId ORDER BY ts.startDateTime", TimeSlot.class)
                .setParameter("specialistId", specialistId)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<TimeSlot> findAvailableSlots(int specialistId) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT ts FROM TimeSlot ts WHERE ts.specialist.id = :specialistId AND ts.status = :status AND ts.startDateTime > :now ORDER BY ts.startDateTime", TimeSlot.class)
                .setParameter("specialistId", specialistId)
                .setParameter("status", TimeSlotStatus.AVAILABLE)
                .setParameter("now", LocalDateTime.now())
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<TimeSlot> findBySpecialistIdAndStatus(int specialistId, TimeSlotStatus status) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT ts FROM TimeSlot ts WHERE ts.specialist.id = :specialistId AND ts.status = :status ORDER BY ts.startDateTime", TimeSlot.class)
                .setParameter("specialistId", specialistId)
                .setParameter("status", status)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<TimeSlot> findPastAvailableSlots() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT ts FROM TimeSlot ts WHERE ts.status = :status AND ts.endDateTime < :now", TimeSlot.class)
                .setParameter("status", TimeSlotStatus.AVAILABLE)
                .setParameter("now", LocalDateTime.now())
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public void updateExpiredSlots() {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.createQuery(
                "UPDATE TimeSlot ts SET ts.status = :expired WHERE ts.status = :available AND ts.endDateTime < :now")
                .setParameter("expired", TimeSlotStatus.EXPIRED)
                .setParameter("available", TimeSlotStatus.AVAILABLE)
                .setParameter("now", LocalDateTime.now())
                .executeUpdate();
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}