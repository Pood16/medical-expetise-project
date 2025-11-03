package org.medical.experties.enhanced_medical_tele_experties.util;

import org.medical.experties.enhanced_medical_tele_experties.dao.DaoFactory;
import org.medical.experties.enhanced_medical_tele_experties.dao.TimeSlotDao;
import org.medical.experties.enhanced_medical_tele_experties.dao.UserDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.Generalist;
import org.medical.experties.enhanced_medical_tele_experties.entity.Nurse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Specialist;
import org.medical.experties.enhanced_medical_tele_experties.entity.TimeSlot;
import org.medical.experties.enhanced_medical_tele_experties.enums.Specialty;
import org.medical.experties.enhanced_medical_tele_experties.enums.TimeSlotStatus;
import org.medical.experties.enhanced_medical_tele_experties.service.AuthenticationService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class StaffInitializer {
    
    private final UserDao userDao;
    private final TimeSlotDao timeSlotDao;
    private final AuthenticationService authService;
    
    public StaffInitializer() {
        this.userDao = DaoFactory.getInstance().getUserDao();
        this.timeSlotDao = DaoFactory.getInstance().getTimeSlotDao();
        this.authService = ServiceFactory.getInstance().getAuthenticationService();
    }
    
    public void initializeStaff() {
        try {

            if (userDao.existsByEmail("nurse@hospital.com") ||
                userDao.existsByEmail("generalist@hospital.com") ||
                userDao.existsByEmail("cardiologist@hospital.com")
            ) {
                System.out.println("Staff already initialized");
                return;
            }
            
            // Nurses
            createNurse("Alice", "Johnson", "nurse@hospital.com", "password123", "0123456789");
            createNurse("Bob", "Smith", "nurse2@hospital.com", "password123", "0123456790");
            
            // General Doctors
            createGeneralist("Dr. John", "Doe", "generalist@hospital.com", "password123", "0123456791");
            createGeneralist("Dr. Jane", "Wilson", "generalist2@hospital.com", "password123", "0123456792");
            
            // Specialists
            Specialist cardiologist = createSpecialist("Dr. Michael", "Brown", "cardiologist@hospital.com", "password123", "0123456793",
                           Specialty.CARDIOLOGY, new BigDecimal("300.00"));
            createTimeSlotsForSpecialist(cardiologist, 2);

            Specialist dermatologist = createSpecialist("Dr. Sarah", "Davis", "dermatologist@hospital.com", "password123", "0123456794",
                           Specialty.DERMATOLOGY, new BigDecimal("250.00"));
            createTimeSlotsForSpecialist(dermatologist, 2);

            Specialist neurologist = createSpecialist("Dr. Robert", "Miller", "neurologist@hospital.com", "password123", "0123456795",
                           Specialty.NEUROLOGY, new BigDecimal("350.00"));
            createTimeSlotsForSpecialist(neurologist, 2);

            System.out.println("Staff initialization completed successfully");
            
        } catch (Exception e) {
            System.err.println("Error initializing staff: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void createNurse(String firstName, String lastName, String email, String password, String phone) {
        Nurse nurse = new Nurse();
        nurse.setFirstName(firstName);
        nurse.setLastName(lastName);
        nurse.setEmail(email);
        nurse.setPassword(authService.hashPassword(password));
        nurse.setPhone(phone);
        userDao.save(nurse);
        System.out.println("Created nurse: " + email);
    }
    
    private void createGeneralist(String firstName, String lastName, String email, String password, String phone) {
        Generalist generalist = new Generalist();
        generalist.setFirstName(firstName);
        generalist.setLastName(lastName);
        generalist.setEmail(email);
        generalist.setPassword(authService.hashPassword(password));
        generalist.setPhone(phone);
        userDao.save(generalist);
        System.out.println("Created generalist: " + email);
    }
    
    private Specialist createSpecialist(String firstName, String lastName, String email, String password, String phone,
                                Specialty specialty, BigDecimal fee) {
        Specialist specialist = new Specialist();
        specialist.setFirstName(firstName);
        specialist.setLastName(lastName);
        specialist.setEmail(email);
        specialist.setPassword(authService.hashPassword(password));
        specialist.setPhone(phone);
        specialist.setSpecialty(specialty);
        specialist.setFee(fee);
        specialist.setConsultationDuration(30);
        userDao.save(specialist);
        System.out.println("Created specialist: " + email + " (" + specialty + ")");
        return specialist;
    }

    private void createTimeSlotsForSpecialist(Specialist specialist, int daysAhead) {
        LocalDate today = LocalDate.now();
        int slotsCreated = 0;

        for (int day = 0; day < daysAhead; day++) {
            LocalDate date = today.plusDays(day);


            if (date.getDayOfWeek().getValue() >= 6) {
                continue;
            }


            LocalTime startTime = LocalTime.of(9, 0);
            LocalTime endOfDay = LocalTime.of(17, 0);

            while (startTime.isBefore(endOfDay)) {
                LocalDateTime slotStart = LocalDateTime.of(date, startTime);
                LocalDateTime slotEnd = slotStart.plusMinutes(specialist.getConsultationDuration());

                TimeSlot timeSlot = new TimeSlot();
                timeSlot.setSpecialist(specialist);
                timeSlot.setStartDateTime(slotStart);
                timeSlot.setEndDateTime(slotEnd);
                timeSlot.setStatus(TimeSlotStatus.AVAILABLE);

                timeSlotDao.save(timeSlot);
                slotsCreated++;

                startTime = startTime.plusMinutes(specialist.getConsultationDuration());
            }
        }

        System.out.println("Created " + slotsCreated + " time slots for " +
                         specialist.getFirstName() + " " + specialist.getLastName());
    }
}