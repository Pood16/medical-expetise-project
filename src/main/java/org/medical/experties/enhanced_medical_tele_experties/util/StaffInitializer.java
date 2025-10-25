package org.medical.experties.enhanced_medical_tele_experties.util;

import org.medical.experties.enhanced_medical_tele_experties.dao.DaoFactory;
import org.medical.experties.enhanced_medical_tele_experties.dao.UserDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.Generalist;
import org.medical.experties.enhanced_medical_tele_experties.entity.Nurse;
import org.medical.experties.enhanced_medical_tele_experties.entity.Specialist;
import org.medical.experties.enhanced_medical_tele_experties.enums.Specialty;
import org.medical.experties.enhanced_medical_tele_experties.service.AuthenticationService;
import org.medical.experties.enhanced_medical_tele_experties.service.ServiceFactory;

import java.math.BigDecimal;

public class StaffInitializer {
    
    private final UserDao userDao;
    private final AuthenticationService authService;
    
    public StaffInitializer() {
        this.userDao = DaoFactory.getInstance().getUserDao();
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
            
            // Create Nurses
            createNurse("Alice", "Johnson", "nurse@hospital.com", "password123", "0123456789");
            createNurse("Bob", "Smith", "nurse2@hospital.com", "password123", "0123456790");
            
            // Create General Practitioners
            createGeneralist("Dr. John", "Doe", "generalist@hospital.com", "password123", "0123456791");
            createGeneralist("Dr. Jane", "Wilson", "generalist2@hospital.com", "password123", "0123456792");
            
            // Create Specialists
            createSpecialist("Dr. Michael", "Brown", "cardiologist@hospital.com", "password123", "0123456793", 
                           Specialty.CARDIOLOGY, new BigDecimal("300.00"));
            createSpecialist("Dr. Sarah", "Davis", "dermatologist@hospital.com", "password123", "0123456794", 
                           Specialty.DERMATOLOGY, new BigDecimal("250.00"));
            createSpecialist("Dr. Robert", "Miller", "neurologist@hospital.com", "password123", "0123456795", 
                           Specialty.NEUROLOGY, new BigDecimal("350.00"));
            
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
    
    private void createSpecialist(String firstName, String lastName, String email, String password, String phone,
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
    }
}