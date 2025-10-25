package org.medical.experties.enhanced_medical_tele_experties.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import org.medical.experties.enhanced_medical_tele_experties.enums.Role;

import java.util.List;

@Entity
@DiscriminatorValue("NURSE")
public class Nurse extends User {

    @OneToMany(mappedBy = "registeredBy")
    private List<Patient> patientsList;

    public Nurse() {}

    public Nurse(String lastName, String firstName, String email, String password, String phone) {
        super(lastName, firstName, email, password, phone);
    }

    public List<Patient> getPatientsList() {
        return patientsList;
    }

    public void setPatientsList(List<Patient> patientsList) {
        this.patientsList = patientsList;
    }

    @Override
    public Role getRole() {
        return Role.NURSE;
    }
}

