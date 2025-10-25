package org.medical.experties.enhanced_medical_tele_experties.entity;

import jakarta.persistence.*;
import org.medical.experties.enhanced_medical_tele_experties.enums.ProcedureType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "technical_procedures")
public class TechnicalProcedure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProcedureType procedureType;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal cost;

    @Column(nullable = false)
    private LocalDateTime performedAt;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String results;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "consultation_id", nullable = false)
    private Consultation consultation;

    @PrePersist
    protected void onCreate() {
        if (this.performedAt == null) {
            this.performedAt = LocalDateTime.now();
        }
        if (this.cost == null && this.procedureType != null) {
            this.cost = this.procedureType.getDefaultCost();
        }
    }

    public TechnicalProcedure() {}

    public TechnicalProcedure(ProcedureType procedureType, Consultation consultation) {
        this.procedureType = procedureType;
        this.consultation = consultation;
        this.cost = procedureType.getDefaultCost();
        this.performedAt = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ProcedureType getProcedureType() {
        return procedureType;
    }

    public void setProcedureType(ProcedureType procedureType) {
        this.procedureType = procedureType;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public LocalDateTime getPerformedAt() {
        return performedAt;
    }

    public void setPerformedAt(LocalDateTime performedAt) {
        this.performedAt = performedAt;
    }

    public String getResults() {
        return results;
    }

    public void setResults(String results) {
        this.results = results;
    }

    public Consultation getConsultation() {
        return consultation;
    }

    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
    }
}
