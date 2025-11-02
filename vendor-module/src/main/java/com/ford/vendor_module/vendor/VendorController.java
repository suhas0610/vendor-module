package com.ford.vendor_module.vendor;

import com.ford.vendor_module.request.TrainerRequest;
import com.ford.vendor_module.request.TrainingRequest;
import com.ford.vendor_module.trainer.Trainer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@RestController
@RequestMapping("/api/vendor")
public class VendorController {

        @Autowired
        private VendorService vendorService;

        @PostMapping
        public Vendor createVendor(@RequestBody Vendor vendor) {
            return vendorService.registerVendor(vendor);
        }

        @GetMapping("/all")
        public List<Vendor> getAllVendors() {
            return vendorService.getAllVendors();
        }

        @GetMapping("/{id}")
        public Vendor getVendorById(@PathVariable Integer id) {
            return vendorService.getVendorById(id);
        }

        @PutMapping("/{id}")
        public Vendor updateVendor(@PathVariable Integer id, @RequestBody Vendor vendor) {
            return vendorService.updateVendor(id, vendor);
        }

        @DeleteMapping("/{id}")
        public Vendor deactivateVendor(@PathVariable Integer id) {
            return vendorService.deactivateVendor(id); // Marks status = INACTIVE
        }


        @GetMapping("/{vendorId}/training-requests")
    public ResponseEntity<List<TrainingRequest>> getAllTrainingRequests(@PathVariable Integer vendorId) {
        try {
            List<TrainingRequest> trainingRequests = vendorService.getAllTrainingRequests(vendorId);
            return ResponseEntity.ok(trainingRequests);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        }
    }

    @PostMapping("/{vendorId}/submit-trainer/request/{requestId}")
    public TrainerRequest submitTrainerProfile(
            @PathVariable Integer vendorId,
            @PathVariable Integer requestId,
            @RequestBody Trainer trainerProfile) {
        return vendorService.submitTrainerProfile(vendorId,requestId,trainerProfile);
    }


    @GetMapping("/{vendorId}/trainer-status")
    public ResponseEntity<List<TrainerRequest>> getAllTrainerStatuses(@PathVariable Integer vendorId) {
        try {
            List<TrainerRequest> trainerStatuses = vendorService.getAllTrainerStatus(vendorId);
            return ResponseEntity.ok(trainerStatuses);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage(), e);
        }
    }
}



