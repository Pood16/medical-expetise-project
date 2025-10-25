package org.medical.experties.enhanced_medical_tele_experties.entity;

import jakarta.persistence.*;
import org.medical.experties.enhanced_medical_tele_experties.enums.Role;
import org.medical.experties.enhanced_medical_tele_experties.enums.Specialty;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@DiscriminatorValue("SPECIALIST")
public class Specialist extends User {

    @Enumerated(EnumType.STRING)
    @Column(nullable = true)
    private Specialty specialty;

    @Column(nullable = true, precision = 10, scale = 2)
    private BigDecimal fee;

    @Column(name = "consultation_duration", nullable = true)
    private Integer consultationDuration = 30;

    @OneToMany(mappedBy = "specialist", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TimeSlot> availableTimeSlots = new ArrayList<>();

    @OneToMany(mappedBy = "specialist", fetch = FetchType.LAZY)
    private List<ExpertiseRequest> myRequests = new ArrayList<>();



    public Specialist() {}

    public Specialist(String firstName, String lastName, String email, String password, String phone) {
        super(firstName, lastName, email, password, phone);
    }


    public Specialist(String firstName, String lastName, String email, String password, String phone, Role role, Specialty specialty, BigDecimal fee, Integer consultationDuration, List<TimeSlot> availableTimeSlots) {
        super(firstName, lastName, email, password, phone);
        this.specialty = specialty;
        this.fee = fee;
        this.consultationDuration = consultationDuration;
        this.availableTimeSlots = availableTimeSlots;
    }

    public Specialty getSpecialty() {
        return specialty;
    }

    public void setSpecialty(Specialty specialty) {
        this.specialty = specialty;
    }

    public BigDecimal getFee() {
        return fee;
    }

    public void setFee(BigDecimal fee) {
        this.fee = fee;
    }

    public Integer getConsultationDuration() {
        return consultationDuration;
    }

    public void setConsultationDuration(Integer consultationDuration) {
        this.consultationDuration = consultationDuration;
    }


    public List<ExpertiseRequest> getMyRequests() {
        return myRequests;
    }

    public void setMyRequests(List<ExpertiseRequest> myRequests) {
        this.myRequests = myRequests;
    }

    public List<TimeSlot> getAvailableTimeSlots() {
        if(availableTimeSlots == null) {
            availableTimeSlots = new ArrayList<>();
        }
        return availableTimeSlots;
    }

    public void setAvailableTimeSlots(List<TimeSlot> availableTimeSlots) {
        this.availableTimeSlots = availableTimeSlots;
    }

    @Override
    public Role getRole() {
        return Role.SPECIALIST;
    }
}
