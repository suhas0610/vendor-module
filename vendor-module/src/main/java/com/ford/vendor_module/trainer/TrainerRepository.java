package com.ford.vendor_module.trainer;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TrainerRepository extends JpaRepository<Trainer, Integer> {

    Optional<Trainer>  findByTrainerEmail(String trainerEmail);
}
