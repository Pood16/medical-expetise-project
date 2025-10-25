package org.medical.experties.enhanced_medical_tele_experties.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import org.medical.experties.enhanced_medical_tele_experties.enums.Role;

import java.util.ArrayList;
import java.util.List;

@Entity
@DiscriminatorValue("GENERAL_PRACTITIONER")
public class Generalist extends User {

    public static final double CONSULTATION_COST = 150.0;

    @OneToMany(mappedBy = "generalist")
    private List<Consultation> consultations = new ArrayList<>();

    public Generalist() {}

    public Generalist(String lastName, String firstName, String email, String password, String phone) {
        super(lastName, firstName, email, password, phone);
        this.consultations = new ArrayList<>();
    }

    public List<Consultation> getConsultations() {
        if (consultations == null){
            consultations = new ArrayList<>();
        }
        return consultations;
    }

    public void setConsultations(List<Consultation> consultations) {
        this.consultations = consultations;
    }

    @Override
    public Role getRole() {
        return Role.GENERALIST;
    }
}

