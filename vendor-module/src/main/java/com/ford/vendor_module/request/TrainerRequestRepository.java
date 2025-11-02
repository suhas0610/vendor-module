package com.ford.vendor_module.request;

import com.ford.vendor_module.vendor.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TrainerRequestRepository extends JpaRepository<TrainerRequest,Integer> {
    List<TrainerRequest> findByTrainingRequest(TrainingRequest trainingRequest);



    List<TrainerRequest> findByVendor(Vendor vendor);

    boolean existsByVendor_VendorIdAndTrainingRequest_RequestIdAndTrainerIsNotNull(Integer vendorId, Integer requestId);

    Optional<TrainerRequest> findByVendor_VendorIdAndTrainingRequest_RequestId(Integer vendorId, Integer requestId);
}
