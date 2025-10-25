package org.medical.experties.enhanced_medical_tele_experties.entity;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "expertise_responses")
public class ExpertiseResponse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Lob
    @Column(name = "specialist_opinion")
    private String specialistOpinion;

    @Lob
    @Column(name = "specialist_recommendations")
    private String specialistRecommendations;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToOne(optional = false)
    @JoinColumn(name = "request_id", nullable = false)
    private ExpertiseRequest request;

    @PrePersist
    public void onCreate(){
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate(){
        this.updatedAt = LocalDateTime.now();
    }

    public ExpertiseResponse(){}

    public ExpertiseResponse(String specialistOpinion, String specialistRecommendations, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.specialistOpinion = specialistOpinion;
        this.specialistRecommendations = specialistRecommendations;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSpecialistOpinion() {
        return specialistOpinion;
    }

    public void setSpecialistOpinion(String specialistOpinion) {
        this.specialistOpinion = specialistOpinion;
    }

    public String getSpecialistRecommendations() {
        return specialistRecommendations;
    }

    public void setSpecialistRecommendations(String specialistRecommendations) {
        this.specialistRecommendations = specialistRecommendations;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public ExpertiseRequest getRequest() {
        return request;
    }

    public void setRequest(ExpertiseRequest request) {
        this.request = request;
    }
}
