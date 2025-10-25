package org.medical.experties.enhanced_medical_tele_experties.enums;


public enum Specialty {
    CARDIOLOGY("Cardiologie"),
    PULMONOLOGY("Pneumologie"),
    DERMATOLOGY("Dermatologie"),
    NEUROLOGY("Neurologie"),
    ENDOCRINOLOGY("Endocrinologie"),
    ORTHOPEDICS("Orthopédie"),
    PSYCHIATRY("Psychiatrie");

    private final String displayName;

    Specialty(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
