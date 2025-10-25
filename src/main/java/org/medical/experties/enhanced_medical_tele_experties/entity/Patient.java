package org.medical.experties.enhanced_medical_tele_experties.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.medical.experties.enhanced_medical_tele_experties.enums.Gender;
import org.medical.experties.enhanced_medical_tele_experties.enums.QueueStatus;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "patients")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "First name is required")
    @Size(max = 50)
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 50)
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "date_of_birth", nullable = false)
    private LocalDate birthDate;

    @NotBlank(message = "Social security number is required")
    @Size(min = 10, max = 15)
    @Column(name = "social_security_number", nullable = false, unique = true, length = 15)
    private String socialSecurityNumber;

    private String address;

    @Column(length = 20)
    private String phone;

    @Column(name = "health_insurance")
    private String healthInsurance;



    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Lob
    @Column(name = "allergies", columnDefinition = "TEXT")
    private String allergies;

    @Lob
    @Column(name = "medical_history", columnDefinition = "TEXT")
    private String medicalHistory;

    @Lob
    @Column(name = "current_treatment", columnDefinition = "TEXT")
    private String currentTreatment;

    @Column(name = "registered_at", nullable = false, updatable = false)
    private LocalDateTime registeredAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate(){
        this.registeredAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();

    }

    @PreUpdate
    public void onUpdate(){
        this.updatedAt = LocalDateTime.now();
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "registered_by")
    private Nurse registeredBy;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<VitalSign> vitalSignsList = new ArrayList<>();

    @OneToMany(mappedBy = "patient", fetch = FetchType.LAZY)
    private List<Consultation> listOfConsultations = new ArrayList<>();

    @OneToOne(mappedBy = "patient", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private WaitingQueue queueEntry;

    public Patient() {}

    public Patient(String firstName, String lastName, LocalDate birthDate, String socialSecurityNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.socialSecurityNumber = socialSecurityNumber;

    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getSocialSecurityNumber() {
        return socialSecurityNumber;
    }

    public void setSocialSecurityNumber(String socialSecurityNumber) {
        this.socialSecurityNumber = socialSecurityNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getHealthInsurance() {
        return healthInsurance;
    }

    public void setHealthInsurance(String healthInsurance) {
        this.healthInsurance = healthInsurance;
    }

    public boolean getInWaitingQueue() {
        return queueEntry != null && queueEntry.getStatus() == QueueStatus.WAITING;
    }
    public QueueStatus getInWaitingQueueStatus() {
        return queueEntry.getStatus();
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getAllergies() {
        return allergies;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    public String getCurrentTreatment() {
        return currentTreatment;
    }

    public void setCurrentTreatment(String currentTreatment) {
        this.currentTreatment = currentTreatment;
    }

    public Nurse getRegisteredBy() {
        return registeredBy;
    }

    public void setRegisteredBy(Nurse registeredBy) {
        this.registeredBy = registeredBy;
    }

    public String getRegisteredAt() {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
            return registeredAt.format(formatter);

    }


    public void setRegisteredAt(LocalDateTime registeredAt) {
        this.registeredAt = registeredAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public WaitingQueue getQueueEntry() {
        return queueEntry;
    }

    public void setQueueEntry(WaitingQueue queueEntry) {
        this.queueEntry = queueEntry;
    }

    public BigDecimal calculateBMI() {
        VitalSign latestVital = getLatestVitalSign();
        if (latestVital != null && latestVital.getWeight() != null && latestVital.getHeight() != null && latestVital.getHeight() > 0) {
            double heightInMeters = latestVital.getHeight() / 100.0;
            double bmi = latestVital.getWeight() / (heightInMeters * heightInMeters);
            return BigDecimal.valueOf(bmi).setScale(2, RoundingMode.HALF_UP);
        }
        return null;
    }

    public VitalSign getLatestVitalSign() {
        return vitalSignsList.stream()
                .max((v1, v2) -> v1.getRecordedAt().compareTo(v2.getRecordedAt()))
                .orElse(null);
    }
    
    public int getAge() {
        if (birthDate != null) {
            return LocalDate.now().getYear() - birthDate.getYear();
        }
        return 0;
    }

    public List<VitalSign> getVitalSignsList() {
        return vitalSignsList;
    }

    public void setVitalSignsList(List<VitalSign> vitalSignsList) {
        this.vitalSignsList = vitalSignsList;
    }

    public List<Consultation> getListOfConsultations() {
        return listOfConsultations;
    }

    public void setListOfConsultations(List<Consultation> listOfConsultations) {
        this.listOfConsultations = listOfConsultations;
    }


}
