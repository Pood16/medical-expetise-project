package org.medical.experties.enhanced_medical_tele_experties.dao.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.medical.experties.enhanced_medical_tele_experties.dao.PatientDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.Patient;
import org.medical.experties.enhanced_medical_tele_experties.entity.VitalSign;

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
                "SELECT DISTINCT p FROM Patient p " +
                "LEFT JOIN FETCH p.vitalSignsList " +
                "LEFT JOIN FETCH p.queueEntry " +
                "LEFT JOIN FETCH p.registeredBy " +
                "WHERE p.socialSecurityNumber = :ssn", Patient.class)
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
    
    @Override
    public List<Patient> findPatientsInWaitingQueueWithLatesVitalSigns() {
        EntityManager em = getEntityManager();
        String sql =  "SELECT DISTINCT p FROM Patient p " +
                "LEFT JOIN FETCH p.vitalSignsList v " +
                "JOIN p.queueEntry wq " +
                "WHERE wq.status = 'WAITING' " ;
//                "ORDER BY wq.addedAt, p.id, v.recordedAt DESC";;
        try {
            TypedQuery<Patient> query = em.createQuery(sql, Patient.class);
            List<Patient> patients = query.getResultList();
            return patients.stream()
                    .peek(patient -> {
                        VitalSign latest = patient.getLatestVitalSign();
                        if (latest != null) {
                            patient.getVitalSignsList().clear();
                            patient.getVitalSignsList().add(latest);
                        }
                    })
                    .toList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public Optional<Patient> findByIdWithRelationships(Integer id) {
        EntityManager em = getEntityManager();
        try {
            List<Patient> patients = em.createQuery(
                "SELECT DISTINCT p FROM Patient p " +
                "LEFT JOIN FETCH p.vitalSignsList " +
                "LEFT JOIN FETCH p.queueEntry " +
                "LEFT JOIN FETCH p.registeredBy " +
                "WHERE p.id = :id", Patient.class)
                .setParameter("id", id)
                .getResultList();
            return patients.isEmpty() ? Optional.empty() : Optional.of(patients.get(0));
        } finally {
            em.close();
        }
    }
}