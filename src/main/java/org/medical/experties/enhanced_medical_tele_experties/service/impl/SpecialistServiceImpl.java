package org.medical.experties.enhanced_medical_tele_experties.service.impl;

import org.medical.experties.enhanced_medical_tele_experties.dao.DaoFactory;
import org.medical.experties.enhanced_medical_tele_experties.dao.SpecialistDao;
import org.medical.experties.enhanced_medical_tele_experties.dao.TimeSlotDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.Specialist;
import org.medical.experties.enhanced_medical_tele_experties.entity.TimeSlot;
import org.medical.experties.enhanced_medical_tele_experties.enums.Specialty;
import org.medical.experties.enhanced_medical_tele_experties.enums.TimeSlotStatus;
import org.medical.experties.enhanced_medical_tele_experties.service.SpecialistService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class SpecialistServiceImpl implements SpecialistService {
    
    private final SpecialistDao specialistDao;
    private final TimeSlotDao timeSlotDao;
    
    public SpecialistServiceImpl() {
        DaoFactory factory = DaoFactory.getInstance();
        this.specialistDao = factory.getSpecialistDao();
        this.timeSlotDao = factory.getTimeSlotDao();
    }
    
    @Override
    public Specialist updateProfile(int specialistId, Specialty specialty, BigDecimal fee) {
        Optional<Specialist> specialistOpt = specialistDao.findById(specialistId);
        if (specialistOpt.isPresent()) {
            Specialist specialist = specialistOpt.get();
            specialist.setSpecialty(specialty);
            specialist.setFee(fee);
            specialist.setConsultationDuration(30); // Fixed 30 minutes
            return specialistDao.update(specialist);
        }
        throw new IllegalArgumentException("Specialist not found with id: " + specialistId);
    }
    
    @Override
    public List<TimeSlot> getTimeSlotsBySpecialist(int specialistId) {
        return timeSlotDao.findBySpecialistId(specialistId);
    }
    
    @Override
    public TimeSlot createTimeSlot(int specialistId, LocalDateTime startDateTime, LocalDateTime endDateTime) {
        Optional<Specialist> specialistOpt = specialistDao.findById(specialistId);
        if (specialistOpt.isPresent()) {
            TimeSlot timeSlot = new TimeSlot();
            timeSlot.setSpecialist(specialistOpt.get());
            timeSlot.setStartDateTime(startDateTime);
            timeSlot.setEndDateTime(endDateTime);
            timeSlot.setStatus(TimeSlotStatus.AVAILABLE);
            return timeSlotDao.save(timeSlot);
        }
        throw new IllegalArgumentException("Specialist not found with id: " + specialistId);
    }
    
    @Override
    public void updateExpiredTimeSlots() {
        timeSlotDao.updateExpiredSlots();
    }
    
    @Override
    public TimeSlot reserveTimeSlot(int timeSlotId) {
        Optional<TimeSlot> timeSlotOpt = timeSlotDao.findById(timeSlotId);
        if (timeSlotOpt.isPresent()) {
            TimeSlot timeSlot = timeSlotOpt.get();
            if (timeSlot.isAvailable()) {
                timeSlot.setStatus(TimeSlotStatus.RESERVED);
                return timeSlotDao.update(timeSlot);
            }
            throw new IllegalStateException("Time slot is not available");
        }
        throw new IllegalArgumentException("Time slot not found with id: " + timeSlotId);
    }
    
    @Override
    public TimeSlot cancelTimeSlot(int timeSlotId) {
        Optional<TimeSlot> timeSlotOpt = timeSlotDao.findById(timeSlotId);
        if (timeSlotOpt.isPresent()) {
            TimeSlot timeSlot = timeSlotOpt.get();
            timeSlot.setStatus(TimeSlotStatus.AVAILABLE);
            return timeSlotDao.update(timeSlot);
        }
        throw new IllegalArgumentException("Time slot not found with id: " + timeSlotId);
    }
}