package org.medical.experties.enhanced_medical_tele_experties.enums;

import java.math.BigDecimal;

public enum ProcedureType {
    RADIOGRAPHY("X-Ray", new BigDecimal("200.00")),
    ULTRASOUND("Ultrasound", new BigDecimal("300.00")),
    MRI("MRI", new BigDecimal("800.00")),
    ELECTROCARDIOGRAM("Electrocardiogram", new BigDecimal("150.00")),
    LASER_DERMATOLOGY("Dermatological Laser", new BigDecimal("400.00")),
    FUNDUS_EXAM("Eye Fundus Examination", new BigDecimal("250.00")),
    BLOOD_TEST("Blood Test", new BigDecimal("100.00")),
    URINE_TEST("Urine Test", new BigDecimal("80.00"));

    private final String displayName;
    private final BigDecimal defaultCost;

    ProcedureType(String displayName, BigDecimal defaultCost) {
        this.displayName = displayName;
        this.defaultCost = defaultCost;
    }

    public String getDisplayName() {
        return displayName;
    }

    public BigDecimal getDefaultCost() {
        return defaultCost;
    }
}