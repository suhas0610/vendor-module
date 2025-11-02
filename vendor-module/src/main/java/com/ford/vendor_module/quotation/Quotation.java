package com.ford.vendor_module.quotation;

import com.ford.vendor_module.vendor.Vendor;
import com.ford.vendor_module.request.TrainingRequest;
import jakarta.persistence.*;
import com.ford.vendor_module.trainer.Trainer;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity

@Table(name = "quotations")


public class Quotation {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer quotationId;

    // Many Quotations for one Trainer
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trainer_id", nullable = false)
    @NotNull(message = "Quotation must be linked to a trainer")
    private Trainer trainer;

    // Many Quotations from one Vendor
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vendor_id", nullable = false)
    @NotNull(message = "Quotation must be linked to a vendor")
    private Vendor vendor;

    // Many Quotations for one Request
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "training_request_id", nullable = false)
    @NotNull(message = "Quotation must be linked to a request")
    private TrainingRequest trainingRequest;

    @NotNull(message = "Base cost cannot be null")
    @Min(value = 0)
    private Double baseCost;


    @NotNull(message = "Base cost cannot be null")
    @Min(value = 0)
    private Double travelExpenses;


    @NotNull(message = "Base cost cannot be null")
    @Min(value = 0)
    private Double accommodationExpenses;


    @NotNull(message = "Accomodation cost cannot be null")
    @Min(value = 0)
    private Double totalCost;

    public Quotation() {
    }

    public Quotation(Trainer trainer, Vendor vendor, TrainingRequest trainingRequest, Double baseCost, Double travelExpenses, Double accommodationExpenses, Double totalCost) {
        this.trainer = trainer;
        this.vendor = vendor;
        this.trainingRequest = trainingRequest;
        this.baseCost = baseCost;
        this.travelExpenses = travelExpenses;
        this.accommodationExpenses = accommodationExpenses;
        this.totalCost = totalCost;
    }

    public Integer getQuotationId() {
        return quotationId;
    }

    public void setQuotationId(Integer quotationId) {
        this.quotationId = quotationId;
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

    public TrainingRequest getRequest() {
        return trainingRequest;
    }

    public void setRequest(TrainingRequest trainingRequest) {
        this.trainingRequest = trainingRequest;
    }

    public Double getBaseCost() {
        return baseCost;
    }

    public void setBaseCost(Double baseCost) {
        this.baseCost = baseCost;
    }

    public Double getTravelExpenses() {
        return travelExpenses;
    }

    public void setTravelExpenses(Double travelExpenses) {
        this.travelExpenses = travelExpenses;
    }

    public Double getAccommodationExpenses() {
        return accommodationExpenses;
    }

    public void setAccommodationExpenses(Double accommodationExpenses) {
        this.accommodationExpenses = accommodationExpenses;
    }

    public Double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(Double totalCost) {
        this.totalCost = totalCost;
    }
}
