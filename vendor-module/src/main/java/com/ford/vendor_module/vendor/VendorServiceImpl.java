package com.ford.vendor_module.vendor;

import com.ford.vendor_module.request.TrainerRequest;
import com.ford.vendor_module.request.TrainerRequestRepository;
import com.ford.vendor_module.request.TrainingRequest;
import com.ford.vendor_module.request.TrainingRequestRepository;
import com.ford.vendor_module.trainer.Trainer;
import com.ford.vendor_module.trainer.TrainerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class VendorServiceImpl implements VendorService {

    VendorRepository vendorRepository;
    TrainingRequestRepository trainingRequestRepository;
    TrainerRepository trainerRepository;
    TrainerRequestRepository trainerRequestRepository;

    //Repository Injection
    @Autowired
    public VendorServiceImpl(VendorRepository vendorRepository , TrainingRequestRepository trainingRequestRepository , TrainerRepository trainerRepository , TrainerRequestRepository trainerRequestRepository ) {
        this.vendorRepository = vendorRepository;
        this.trainingRequestRepository = trainingRequestRepository;
        this.trainerRepository = trainerRepository;
        this.trainerRequestRepository = trainerRequestRepository;
    }

    // New Registration - L&D
    @Override
    public Vendor registerVendor(Vendor vendor) {
        //updating the log attributes and default value of status
        vendor.setCreatedAt(OffsetDateTime.now());
        vendor.setUpdatedAt(OffsetDateTime.now());
        if (vendor.getStatus() == null) {
            vendor.setStatus(Vendor.VendorStatus.ACTIVE);
        }
        return vendorRepository.save(vendor);
    }

    // Get Vendor by ID - L&D
    @Override
    public Vendor getVendorById(Integer vendorId) {
        return vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found with ID: " + vendorId));
    }

    // Update Vendor - L&D

    @Override
    public Vendor updateVendor(Integer vendorId, Vendor vendorDetails) {

        Vendor existingVendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found with ID: " + vendorId));

        existingVendor.setVendorName(vendorDetails.getVendorName());
        existingVendor.setContactPerson(vendorDetails.getContactPerson());
        existingVendor.setContactEmail(vendorDetails.getContactEmail());
        existingVendor.setContactPhone(vendorDetails.getContactPhone());
        existingVendor.setAddress(vendorDetails.getAddress());
        existingVendor.setStatus(vendorDetails.getStatus());
        existingVendor.setUpdatedAt(OffsetDateTime.now());

        return vendorRepository.save(existingVendor);
    }

    // Soft Delete Vendor - L&D(marking status as INACTIVE
    @Override
    public Vendor deactivateVendor(Integer vendorId) {

        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found with ID: " + vendorId));

        vendor.setStatus(Vendor.VendorStatus.INACTIVE);
        vendor.setUpdatedAt(OffsetDateTime.now());
        vendorRepository.save(vendor);
        return vendor;

    }

    // Get All Vendors - L&D
    @Override
    public List<Vendor> getAllVendors() {
        return vendorRepository.findAll();
    }

    @Override
    public List<TrainingRequest> getAllTrainingRequests(Integer vendorId) {
        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        return trainingRequestRepository.findByStatus(TrainingRequest.RequestStatus.PUBLISHED);
    }

    public TrainerRequest submitTrainerProfile(Integer vendorId, Integer requestId, Trainer trainerInput) {

        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found with ID: " + vendorId));

        TrainingRequest request = trainingRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Training Request not found with ID: " + requestId));

        boolean trainerAlreadyExists = trainerRequestRepository
                .existsByVendor_VendorIdAndTrainingRequest_RequestIdAndTrainerIsNotNull(vendorId, requestId);
        if (trainerAlreadyExists) {
            throw new RuntimeException("Vendor has already submitted a trainer profile for this request.");
        }
        Optional<Trainer> existingTrainerOpt = trainerRepository.findByTrainerEmail(trainerInput.getTrainerEmail());
        Trainer trainerToUse;

        if (existingTrainerOpt.isPresent()) {
            trainerToUse = existingTrainerOpt.get();
        } else {
            trainerInput.setVendor(vendor);
            trainerToUse = trainerRepository.save(trainerInput);
        }

        TrainerRequest mapping = trainerRequestRepository
                .findByVendor_VendorIdAndTrainingRequest_RequestId(vendorId, requestId)
                .orElseThrow(() -> new RuntimeException("TrainerRequest mapping not found for vendor and request."));

        mapping.setTrainer(trainerToUse);
        mapping.setStatus(TrainerRequest.MappingStatus.SUBMITTED);
        mapping.setSubmittedAt(OffsetDateTime.now());
        mapping.setUpdatedAt(OffsetDateTime.now());
        mapping.setYear(OffsetDateTime.now().getYear());

        return trainerRequestRepository.save(mapping);



    }

    @Override
    public List<TrainerRequest> getAllTrainerStatus(Integer vendorId) {
        Vendor vendor = vendorRepository.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found with ID: " + vendorId));
        return trainerRequestRepository.findByVendor(vendor);
    }


}
