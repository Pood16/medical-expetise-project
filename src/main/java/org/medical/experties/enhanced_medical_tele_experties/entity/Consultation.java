package org.medical.experties.enhanced_medical_tele_experties.entity;

import jakarta.persistence.*;
import org.medical.experties.enhanced_medical_tele_experties.enums.ConsultationStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "consultations")
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "general_id", nullable = false)
    private Generalist generalist;

    @Column(nullable = false)
    private LocalDateTime consultationDate;

    @Lob
    @Column(nullable = false, columnDefinition = "TEXT")
    private String reason;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String observations;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private ConsultationStatus status = ConsultationStatus.PENDING;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String diagnostic;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String treatment;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal cost = new BigDecimal("150.00");

    @OneToMany(mappedBy = "consultation", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TechnicalProcedure> technicalProcedures = new ArrayList<>();

    @OneToOne(mappedBy = "consultation", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private ExpertiseRequest expertiseRequest;

    @PrePersist
    protected void onCreate() {
        if (this.consultationDate == null) {
            this.consultationDate = LocalDateTime.now();
        }
        if (this.status == null) {
            this.status = ConsultationStatus.PENDING;
        }
        if (this.cost == null) {
            this.cost = new BigDecimal("150.00");
        }
    }

    public Consultation() {}

    public Consultation(Patient patient, Generalist generalist, LocalDateTime consultationDate, String reason, String observations, ConsultationStatus status, String diagnostic, String treatment, BigDecimal cost, List<TechnicalProcedure> technicalProcedures, ExpertiseRequest expertiseRequest) {
        this.patient = patient;
        this.generalist = generalist;
        this.consultationDate = consultationDate;
        this.reason = reason;
        this.observations = observations;
        this.status = status;
        this.diagnostic = diagnostic;
        this.treatment = treatment;
        this.cost = cost;
        this.technicalProcedures = technicalProcedures;
        this.expertiseRequest = expertiseRequest;
    }

    public BigDecimal getTotalCost() {

        BigDecimal total = this.cost != null ? this.cost : BigDecimal.ZERO;


        if (technicalProcedures != null && !technicalProcedures.isEmpty()) {
            BigDecimal proceduresCost = technicalProcedures.stream()
                .map(TechnicalProcedure::getCost)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
            total = total.add(proceduresCost);
        }

        if (expertiseRequest != null && expertiseRequest.getSpecialist() != null) {
            BigDecimal expertiseFee = expertiseRequest.getSpecialist().getFee();
            if (expertiseFee != null) {
                total = total.add(expertiseFee);
            }
        }

        return total;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Generalist getGeneralPractitioner() {
        return generalist;
    }

    public void setGeneralPractitioner(Generalist generalist) {
        this.generalist = generalist;
    }

    public LocalDateTime getConsultationDate(){
        return consultationDate;
    }

    public String getConsultationDateTimeFormatted() {
        if (consultationDate == null) return "N/A";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return consultationDate.format(formatter);
    }

    public void setConsultationDate(LocalDateTime consultationDate) {
        this.consultationDate = consultationDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public ConsultationStatus getStatus() {
        return status;
    }

    public void setStatus(ConsultationStatus status) {
        validateStatusTransition(this.status, status);
        this.status = status;
    }

    private void validateStatusTransition(ConsultationStatus currentStatus, ConsultationStatus newStatus) {
        if (currentStatus == ConsultationStatus.TERMINATED && newStatus != ConsultationStatus.TERMINATED) {
            throw new IllegalStateException("Cannot change status from COMPLETED");
        }
        if (currentStatus == ConsultationStatus.CANCELLED && newStatus != ConsultationStatus.CANCELLED) {
            throw new IllegalStateException("Cannot change status from CANCELLED");
        }
    }

    public String getTreatment() {
        return treatment;
    }

    public void setTreatment(String treatment) {
        this.treatment = treatment;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public Generalist getGeneralist() {
        return generalist;
    }

    public void setGeneralist(Generalist generalist) {
        this.generalist = generalist;
    }

    public String getDiagnostic() {
        return diagnostic;
    }

    public void setDiagnostic(String diagnostic) {
        this.diagnostic = diagnostic;
    }

    public List<TechnicalProcedure> getTechnicalProcedures() {
        return technicalProcedures;
    }

    public void setTechnicalProcedures(List<TechnicalProcedure> technicalProcedures) {
        this.technicalProcedures = technicalProcedures;
    }

    public ExpertiseRequest getExpertiseRequest() {
        return expertiseRequest;
    }

    public void setExpertiseRequest(ExpertiseRequest expertiseRequest) {
        this.expertiseRequest = expertiseRequest;
    }

    @Override
    public String toString() {
        return "Consultation{" +
                "id=" + id +
                ", patient=" + patient +
                ", generalist=" + generalist +
                ", consultationDate=" + consultationDate +
                ", reason='" + reason + '\'' +
                ", observations='" + observations + '\'' +
                ", status=" + status +
                ", diagnostic='" + diagnostic + '\'' +
                ", treatment='" + treatment + '\'' +
                ", cost=" + cost +
                ", technicalProcedures=" + technicalProcedures +
                ", expertiseRequest=" + expertiseRequest +
                '}';
    }
}
