package org.medical.experties.enhanced_medical_tele_experties.dao;

import org.medical.experties.enhanced_medical_tele_experties.entity.Specialist;
import org.medical.experties.enhanced_medical_tele_experties.enums.Specialty;

import java.util.List;

public interface SpecialistDao extends GenericDao<Specialist, Integer> {
    
    List<Specialist> findBySpecialty(Specialty specialty);
    
    List<Specialist> findBySpecialtyOrderByFee(Specialty specialty);
}