package org.medical.experties.enhanced_medical_tele_experties.dao.impl;

import jakarta.persistence.EntityManager;
import org.medical.experties.enhanced_medical_tele_experties.dao.SpecialistDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.Specialist;
import org.medical.experties.enhanced_medical_tele_experties.enums.Specialty;

import java.util.List;

public class SpecialistDaoImpl extends GenericDaoImpl<Specialist, Integer> implements SpecialistDao {
    
    public SpecialistDaoImpl() {
        super(Specialist.class);
    }
    
    @Override
    public List<Specialist> findBySpecialty(Specialty specialty) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT s FROM Specialist s WHERE s.specialty = :specialty", Specialist.class)
                .setParameter("specialty", specialty)
                .getResultList();
        } finally {
            em.close();
        }
    }
    
    @Override
    public List<Specialist> findBySpecialtyOrderByFee(Specialty specialty) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT s FROM Specialist s WHERE s.specialty = :specialty ORDER BY s.fee ASC", Specialist.class)
                .setParameter("specialty", specialty)
                .getResultList();
        } finally {
            em.close();
        }
    }
}