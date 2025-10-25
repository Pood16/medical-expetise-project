package org.medical.experties.enhanced_medical_tele_experties.entity;

import jakarta.persistence.*;
import org.medical.experties.enhanced_medical_tele_experties.enums.TimeSlotStatus;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
@Table(name = "time_slots")
public class TimeSlot {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "specialist_id", nullable = false)
    private Specialist specialist;

    @Column(nullable = false)
    private LocalDateTime startDateTime;

    @Column(nullable = false)
    private LocalDateTime endDateTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TimeSlotStatus status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToOne(mappedBy = "timeSlot", fetch = FetchType.LAZY)
    private ExpertiseRequest expertiseRequest;


    @PrePersist
    public void onCreate(){
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate(){
        this.updatedAt = LocalDateTime.now();
    }


    public TimeSlot() {}

    public TimeSlot(Specialist specialist, LocalDateTime startDateTime, LocalDateTime endDateTime, TimeSlotStatus status) {
        this.specialist = specialist;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.status = status;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Specialist getSpecialist() {
        return specialist;
    }

    public void setSpecialist(Specialist specialist) {
        this.specialist = specialist;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public void setStartDateTime(LocalDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public void setEndDateTime(LocalDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }

    public TimeSlotStatus getStatus() {
        return status;
    }

    public void setStatus(TimeSlotStatus status) {
        this.status = status;
    }

    public String getFormattedStartDate() {
        return startDateTime != null ? startDateTime.format(DATE_FORMATTER) : null;
    }

    public String getFormattedEndDate() {
        return endDateTime != null ? endDateTime.format(DATE_FORMATTER) : null;
    }

    public String getFormattedCreatedAtDate() {
        return createdAt != null ? createdAt.format(DATE_FORMATTER) : null;
    }

    public String getFormattedStartTime() {
        return startDateTime != null ? startDateTime.format(TIME_FORMATTER) : null;
    }

    public String getFormattedEndTime() {
        return endDateTime != null ? endDateTime.format(TIME_FORMATTER) : null;
    }

    public boolean isAvailable() {
        return this.status == TimeSlotStatus.AVAILABLE && this.startDateTime.isAfter(LocalDateTime.now());
    }

    public boolean isPast() {
        return this.endDateTime.isBefore(LocalDateTime.now());
    }

    public void updateStatusIfPast() {
        if (isPast() && this.status == TimeSlotStatus.AVAILABLE) {
            this.status = TimeSlotStatus.EXPIRED;
        }
    }

    public ExpertiseRequest getExpertiseRequest() {
        return expertiseRequest;
    }

    public void setExpertiseRequest(ExpertiseRequest expertiseRequest) {
        this.expertiseRequest = expertiseRequest;
    }


}

