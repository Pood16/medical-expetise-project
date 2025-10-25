package org.medical.experties.enhanced_medical_tele_experties.dao.impl;

import jakarta.persistence.EntityManager;
import org.medical.experties.enhanced_medical_tele_experties.dao.PatientDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.Patient;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class PatientDaoImpl extends GenericDaoImpl<Patient, Integer> implements PatientDao {
    
    public PatientDaoImpl() {
        super(Patient.class);
    }
    
    @Override
    public Optional<Patient> findBySocialSecurityNumber(String ssn) {
        EntityManager em = getEntityManager();
        try {
            List<Patient> patients = em.createQuery(
                "SELECT p FROM Patient p WHERE p.socialSecurityNumber = :ssn", Patient.class)
                .setParameter("ssn", ssn)
                .getResultList();
            return patients.isEmpty() ? Optional.empty() : Optional.of(patients.get(0));
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<Patient> findByRegistrationDate(LocalDate date) {
        EntityManager em = getEntityManager();
        try {
            LocalDateTime startOfDay = date.atStartOfDay();
            LocalDateTime endOfDay = date.atTime(23, 59, 59);
            
            return em.createQuery(
                "SELECT p FROM Patient p WHERE p.registeredAt BETWEEN :start AND :end ORDER BY p.registeredAt", Patient.class)
                .setParameter("start", startOfDay)
                .setParameter("end", endOfDay)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<Patient> findInWaitingQueue() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT p FROM Patient p WHERE p.inWaitingQueue = true ORDER BY p.registeredAt", Patient.class)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<Patient> findByNurseId(int nurseId) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT p FROM Patient p WHERE p.registeredBy.id = :nurseId", Patient.class)
                .setParameter("nurseId", nurseId)
                .getResultList();
        } finally {
            em.close();
        }
    }
}