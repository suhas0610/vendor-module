package com.ford.vendor_module.request;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ford.vendor_module.quotation.Quotation;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "requests")

public class TrainingRequest {
    @Id

    private Integer requestId;

    @NotBlank(message = "Course name cannot be empty")
    private String course;

    @NotBlank(message = "Duration cannot be empty")
    private String duration;

    @NotNull(message = "Trainee count cannot be null")
    @Min(value = 1, message = "Trainee count must be at least 1")
    private Integer traineeCount;

    @NotNull
    @Enumerated(EnumType.STRING)
    private TrainingRequest.RequestStatus status;

    // One Request can have many Quotations
    @OneToMany(mappedBy = "trainingRequest", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Valid
    @JsonIgnore
    private List<Quotation> quotations = new ArrayList<>();

    // One Request can have many Mappings
    @OneToMany(mappedBy = "trainingRequest", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Valid // Ensures Mapping objects in the list are also validated
    @JsonIgnore
    private List<TrainerRequest> mappings = new ArrayList<>();



    public TrainingRequest() {
    }

    public TrainingRequest(String course, String duration, Integer traineeCount, RequestStatus status) {
        this.course = course;
        this.duration = duration;
        this.traineeCount = traineeCount;
        this.status = status;
    }

    public Integer getRequestId() {
        return requestId;
    }

    public void setRequestId(Integer requestId) {
        this.requestId = requestId;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public Integer getTraineeCount() {
        return traineeCount;
    }

    public void setTraineeCount(Integer traineeCount) {
        this.traineeCount = traineeCount;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public List<Quotation> getQuotations() {
        return quotations;
    }

    public void setQuotations(List<Quotation> quotations) {
        this.quotations = quotations;
    }

    public List<TrainerRequest> getMappings() {
        return mappings;
    }

    public void setMappings(List<TrainerRequest> mappings) {
        this.mappings = mappings;
    }

    @PrePersist
    protected void onCreate() {
        if (this.status == null) {
            this.status = RequestStatus.CREATED;
        }

    }


    public enum RequestStatus {
        CREATED,
        PUBLISHED,
        CLOSED
    }
}
