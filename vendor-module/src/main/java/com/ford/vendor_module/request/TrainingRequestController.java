package com.ford.vendor_module.request;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/request")
public class TrainingRequestController {

    @Autowired
    private TrainingRequestServiceImpl requestService;

    //  creates a new training request
    @PostMapping
    public TrainingRequest createRequest(@RequestBody TrainingRequest request) {
        return requestService.createTrainingRequest(request);
    }

    //  gets all requests
    @GetMapping("/all")
    public List<TrainingRequest> getAllRequests() {
        return requestService.getAllTrainingRequests();
    }

    // gets details of a specific request
    @GetMapping("/{id}")
    public TrainingRequest getRequestById(@PathVariable Integer id) {
        return requestService.getTrainingRequest(id);
    }

    // updates a specific request
    @PutMapping("/{id}")
    public TrainingRequest updateRequest(@RequestBody TrainingRequest request, @PathVariable Integer id) {
        return requestService.updateTrainingRequest(request,id);
    }

    // publishes the request to selected vendors
    @PutMapping("/{id}/publish")
    public TrainingRequest publishToVendors(@PathVariable Integer id) {

        return requestService.publishRequestToVendors(id);
    }
}
