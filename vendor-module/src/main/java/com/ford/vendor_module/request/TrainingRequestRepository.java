package com.ford.vendor_module.request;

import com.ford.vendor_module.vendor.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrainingRequestRepository extends JpaRepository<TrainingRequest,Integer> {
     List<TrainingRequest> findByStatus(TrainingRequest.RequestStatus status) ;



}
