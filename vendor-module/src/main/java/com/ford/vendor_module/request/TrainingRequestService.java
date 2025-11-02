package com.ford.vendor_module.request;


import java.util.List;

public interface TrainingRequestService {
    public TrainingRequest createTrainingRequest(TrainingRequest trainingRequest);
    public TrainingRequest getTrainingRequest(Integer id);
    public List<TrainingRequest> getAllTrainingRequests();
    public TrainingRequest updateTrainingRequest(TrainingRequest trainingRequest,Integer requestId);
    public void deactivateTrainingRequest(Integer requestId);
    public TrainingRequest publishRequestToVendors(Integer requestId);







}
