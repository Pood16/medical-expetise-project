package org.medical.experties.enhanced_medical_tele_experties.service;

import org.medical.experties.enhanced_medical_tele_experties.entity.Specialist;
import org.medical.experties.enhanced_medical_tele_experties.entity.TimeSlot;
import org.medical.experties.enhanced_medical_tele_experties.enums.Specialty;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface SpecialistService {
    
    // US5: Configure Profile
    Specialist updateProfile(int specialistId, Specialty specialty, BigDecimal fee);
    
    // US6: View Time Slots
    List<TimeSlot> getTimeSlotsBySpecialist(int specialistId);
    
    TimeSlot createTimeSlot(int specialistId, LocalDateTime startDateTime, LocalDateTime endDateTime);
    
    void updateExpiredTimeSlots();
    
    TimeSlot reserveTimeSlot(int timeSlotId);
    
    TimeSlot cancelTimeSlot(int timeSlotId);
}