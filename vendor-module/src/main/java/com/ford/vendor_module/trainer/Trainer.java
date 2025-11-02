package com.ford.vendor_module.trainer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ford.vendor_module.quotation.Quotation;
import com.ford.vendor_module.request.TrainerRequest;
import com.ford.vendor_module.vendor.Vendor;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trainer")

public class Trainer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer trainerId;

    // Many trainers can belong to one vendor
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name= "vendor_id", nullable = false)
    @NotNull
    @JsonIgnore
    private Vendor vendor;

    // One trainer can have multiple quotations
    @OneToMany(mappedBy = "trainer", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Quotation> quotations = new ArrayList<>();

    // One Trainer can be part of the organization in many years
    @OneToMany(mappedBy = "trainer", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<TrainerRequest> mappings = new ArrayList<>();



    @NotNull
    private String trainerName;

    @NotNull
    @Email(message = "Trainer email must be a valid email format")
    @Column(unique = true)
    private String trainerEmail;

    @NotNull
    @Size(max =13)
    private String trainerPhone;


    @NotNull(message = "Experience cannot be null")
    @Min(value = 0, message = "Experience must be a positive number or zero")
    private Integer experience;

    @NotNull
    @Size(max = 500)
    private String skills;

    public Trainer() {
    }

    public Trainer(String trainerName, String trainerEmail, String trainerPhone, Integer experience, String skills) {
        this.trainerName = trainerName;
        this.trainerEmail = trainerEmail;
        this.trainerPhone = trainerPhone;
        this.experience = experience;
        this.skills = skills;
    }

    public Integer getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(Integer trainerId) {
        this.trainerId = trainerId;
    }

    public Vendor getVendor() {
        return vendor;
    }

    public void setVendor(Vendor vendor) {
        this.vendor = vendor;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    public String getTrainerEmail() {
        return trainerEmail;
    }

    public void setTrainerEmail(String trainerEmail) {
        this.trainerEmail = trainerEmail;
    }

    public String getTrainerPhone() {
        return trainerPhone;
    }

    public void setTrainerPhone(String trainerPhone) {
        this.trainerPhone = trainerPhone;
    }

    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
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
}
