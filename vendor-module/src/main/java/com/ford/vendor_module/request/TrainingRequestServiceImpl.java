package com.ford.vendor_module.request;

import com.ford.vendor_module.vendor.Vendor;
import com.ford.vendor_module.vendor.VendorRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@Transactional
public class TrainingRequestServiceImpl implements TrainingRequestService {

    TrainingRequestRepository trainingRequestRepository;
    VendorRepository vendorRepository;
    TrainerRequestRepository trainerRequestRepository;

    @Autowired
    public TrainingRequestServiceImpl(TrainingRequestRepository trainingRequestRepository, VendorRepository vendorRepository, TrainerRequestRepository trainerRequestRepository) {
        this.trainingRequestRepository = trainingRequestRepository;
        this.vendorRepository = vendorRepository;
        this.trainerRequestRepository=trainerRequestRepository;
    }




    //Creating Request by L and D
    @Override
    public TrainingRequest createTrainingRequest(TrainingRequest trainingRequest) {
        //trainingRequest.setStatus(TrainingRequest.RequestStatus.CREATED);
        return trainingRequestRepository.save(trainingRequest);
    }



    //Getting Request from Vendor
    @Override
    public TrainingRequest getTrainingRequest(Integer id) {
        return trainingRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TrainingRequest not found with id: "+id));

    }


    //Getting all training requests by L and D
    @Override
    public List<TrainingRequest> getAllTrainingRequests() {
        return trainingRequestRepository.findAll();
    }


    //Update by L and D
    @Override
    public TrainingRequest updateTrainingRequest(TrainingRequest trainingRequest, Integer requestId) {
        TrainingRequest existingRequest = trainingRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("TrainingRequest not found with id: " + requestId));

        existingRequest.setCourse(trainingRequest.getCourse());
        existingRequest.setDuration(trainingRequest.getDuration());
        existingRequest.setTraineeCount(trainingRequest.getTraineeCount());

        if (trainingRequest.getStatus() != null) {
            existingRequest.setStatus(trainingRequest.getStatus());
        }
        return trainingRequestRepository.save(existingRequest);
    }



    @Override
    public void deactivateTrainingRequest(Integer requestId) {
        TrainingRequest existingRequest = trainingRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("TrainingRequest not found with id: " + requestId));

        existingRequest.setStatus(TrainingRequest.RequestStatus.CLOSED);
        trainingRequestRepository.save(existingRequest);
    }



@Override
public TrainingRequest publishRequestToVendors(Integer requestId) {
    TrainingRequest trainingRequest = trainingRequestRepository.findById(requestId)
            .orElseThrow(() -> new RuntimeException("TrainingRequest not found with id: " + requestId));

    if (trainingRequest.getStatus() == TrainingRequest.RequestStatus.CLOSED) {
        throw new IllegalStateException("Cannot publish a closed training request.");
    }

    List<Vendor> activeVendors = vendorRepository.findByStatus(Vendor.VendorStatus.ACTIVE);
    if (activeVendors.isEmpty()) {
        throw new RuntimeException("No active vendors available to publish this request.");
    }

    int currentYear = OffsetDateTime.now().getYear();

    for (Vendor vendor : activeVendors) {
        TrainerRequest mapping = new TrainerRequest();
        mapping.setVendor(vendor);
        mapping.setTrainingRequest(trainingRequest);
        mapping.setYear(currentYear);
        mapping.setStatus(TrainerRequest.MappingStatus.NOT_SUBMITTED);
        mapping.setAssociatedYears(0);
        mapping.setUpdatedAt(OffsetDateTime.now());

        trainerRequestRepository.save(mapping);
        trainingRequest.getMappings().add(mapping);
    }

    trainingRequest.setStatus(TrainingRequest.RequestStatus.PUBLISHED);
    return trainingRequestRepository.save(trainingRequest);
}

}
