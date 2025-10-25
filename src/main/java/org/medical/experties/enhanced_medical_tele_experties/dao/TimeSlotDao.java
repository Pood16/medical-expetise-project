package org.medical.experties.enhanced_medical_tele_experties.dao;

import org.medical.experties.enhanced_medical_tele_experties.entity.TimeSlot;
import org.medical.experties.enhanced_medical_tele_experties.enums.TimeSlotStatus;

import java.time.LocalDateTime;
import java.util.List;

public interface TimeSlotDao extends GenericDao<TimeSlot, Integer> {
    
    List<TimeSlot> findBySpecialistId(int specialistId);
    
    List<TimeSlot> findAvailableSlots(int specialistId);
    
    List<TimeSlot> findBySpecialistIdAndStatus(int specialistId, TimeSlotStatus status);
    
    List<TimeSlot> findPastAvailableSlots();
    
    void updateExpiredSlots();
}