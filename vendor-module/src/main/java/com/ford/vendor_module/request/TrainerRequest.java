package com.ford.vendor_module.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ford.vendor_module.trainer.Trainer;

import com.ford.vendor_module.vendor.Vendor;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.OffsetDateTime;

@Entity
@Table(
        name = "trainer_requests",
        uniqueConstraints = @UniqueConstraint(columnNames = {"trainer_id", "vendor_id", "request_id", "participation_year"})
)
public class TrainerRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer mappingId;

    //Many
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trainer_id")
    @JsonIgnore
    private Trainer trainer;

    //Many Mappings from one Vendor
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vendor_id", nullable = false)
    @NotNull(message = "Mapping must be linked to a vendor")
    @JsonIgnore
    private Vendor vendor;

    // Many Mappings for one Request
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "training_request_id", nullable = false)
    @NotNull(message = "Mapping must be linked to a request")
    @JsonIgnore
    private TrainingRequest trainingRequest;

    @NotNull(message = "Year of participation cannot be null")
    @Min(value = 1900, message = "Year must be a valid year (e.g., 1900 or later)") // Example range
    @Column(name = "participation_year")

    private Integer year;

    @NotNull(message = "Mapping status cannot be null")
    @Enumerated(EnumType.STRING)
    private MappingStatus status;


//    @Size(max = 1000, message = "Remarks cannot exceed 1000 characters")
//    @Column(length = 1000)
//    private String remarks;

    @NotNull
    @Column(nullable = false, updatable = false)
    private OffsetDateTime submittedAt;

    @NotNull
    @Column(nullable = false)
    private OffsetDateTime updatedAt;

    @NotNull
    @Min(value = 0)
    private Integer associatedYears;

    @Size(max = 255, message = "Feedback cannot exceed 255 characters")
    private String feedback;


    @Min(value = 1, message = "Rating must be at least 1")
    @Max(value = 5, message = "Rating cannot exceed 5") // Assuming a 1-5 rating scale
    private Integer rating;


    public TrainerRequest() {}

    public TrainerRequest(Trainer trainer, Vendor vendor, TrainingRequest trainingRequest, Integer year, MappingStatus status, Integer associatedYears, String feedback, Integer rating) {
        this.trainer = trainer;
        this.vendor = vendor;
        this.trainingRequest = trainingRequest;
        this.year = year;
        this.status = status;

        this.associatedYears = associatedYears;
        this.feedback = feedback;
        this.rating = rating;
    }

    public Integer getMappingId() {
        return mappingId;
    }

    public void setMappingId(Integer mappingId) {
        this.mappingId = mappingId;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public Vendor getVendor() {
        return vendor;
    }

    public void setVendor(Vendor vendor) {
        this.vendor = vendor;
    }

    public TrainingRequest getTrainingRequest() {
        return trainingRequest;
    }

    public void setTrainingRequest(TrainingRequest trainingRequest) {
        this.trainingRequest = trainingRequest;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public MappingStatus getStatus() {
        return status;
    }

    public void setStatus(MappingStatus status) {
        this.status = status;
    }

    public OffsetDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(OffsetDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Integer getAssociatedYears() {
        return associatedYears;
    }

    public void setAssociatedYears(Integer associatedYears) {
        this.associatedYears = associatedYears;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    @PrePersist
    protected void onCreate() {
        this.updatedAt = OffsetDateTime.now();
        if (this.status == null) {
            this.status = MappingStatus.NOT_SUBMITTED; // Default status for publish
        }
        if (this.associatedYears == null) {
            this.associatedYears = 0;
        }
        if (this.submittedAt == null) {
            this.submittedAt = OffsetDateTime.now();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = OffsetDateTime.now();
    }
//    public enum MappingStatus {
//        SUBMITTED,
//        SHORTLISTED,
//        SELECTED,
//        REJECTED,
//        ALREADY_SELECTED // For clarity, changed 'Already Selected' to enum constant
//    }
    public enum MappingStatus {
        NOT_SUBMITTED,  // Vendor hasn't submitted the trainer yet
        SUBMITTED,      // Vendor submitted trainer profile
        SHORTLISTED,
        SELECTED,
        REJECTED,
        ALREADY_SELECTED
    }







}
