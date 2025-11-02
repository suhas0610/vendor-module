package com.ford.vendor_module.vendor;

import com.ford.vendor_module.request.TrainerRequest;
import com.ford.vendor_module.request.TrainingRequest;
import com.ford.vendor_module.trainer.Trainer;

import java.util.List;

public interface VendorService {

    public Vendor registerVendor(Vendor vendor);
    public Vendor getVendorById(Integer vendorId);
    public Vendor updateVendor(Integer vendorId, Vendor vendorDetails);
    public Vendor deactivateVendor(Integer vendorId);
    public List<Vendor> getAllVendors();
    public List<TrainingRequest> getAllTrainingRequests(Integer vendorId);
    public TrainerRequest submitTrainerProfile(Integer vendorId , Integer requestId , Trainer trainerProfile);
    public List<TrainerRequest> getAllTrainerStatus(Integer vendorId);
}
