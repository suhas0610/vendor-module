package com.ford.vendor_module.vendor;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ford.vendor_module.quotation.Quotation;
import com.ford.vendor_module.request.TrainerRequest;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;
import java.time.OffsetDateTime;

import com.ford.vendor_module.trainer.Trainer;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vendors")
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer vendorId;

    @NotNull
    private String vendorName;

    @NotNull
    private String contactPerson;

    @Email(message = "Contact email must be a valid email format")
    @NotNull
    private String contactEmail;

    @Size(max = 13, message = "Contact phone cannot exceed `3 characters")
    @NotNull
    private String contactPhone;

    @NotNull
    private String address;

    @NotNull
    @Enumerated(EnumType.STRING)
    private VendorStatus status;

    @NotNull
    @Column( nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @NotNull
    @Column( nullable = false)
    private OffsetDateTime updatedAt;

    // One vendor can have multiple trainers
    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Trainer> trainers = new ArrayList<>();

    // One vendor can have multiple quotations
    @JsonIgnore
    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Quotation> quotations = new ArrayList<>();

    // One vendor could have submitted multiple trainer on different years
    @JsonIgnore
    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<TrainerRequest> mappings = new ArrayList<>();






    public Vendor() {
    }

    public Vendor(String vendorName, String contactPerson, String contactEmail, String contactPhone, String address) {
        this.vendorName = vendorName;
        this.contactPerson = contactPerson;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
        this.address = address;

    }

    public Integer getVendorId() {
        return vendorId;
    }

    public void setVendorId(Integer vendorId) {
        this.vendorId = vendorId;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public VendorStatus getStatus() {
        return status;
    }

    public void setStatus(VendorStatus status) {
        this.status = status;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<Trainer> getTrainers() {
        return trainers;
    }

    public void setTrainers(List<Trainer> trainers) {
        this.trainers = trainers;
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

    public enum VendorStatus {
        ACTIVE,
        INACTIVE
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = OffsetDateTime.now();
        this.updatedAt = OffsetDateTime.now();
        //default status to active on first insertion
        if (this.status == null) {
            this.status = VendorStatus.ACTIVE;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = OffsetDateTime.now();
    }




}
