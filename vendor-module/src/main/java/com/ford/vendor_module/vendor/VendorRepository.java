package com.ford.vendor_module.vendor;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VendorRepository extends JpaRepository<Vendor, Integer> {

    List<Vendor> findByStatus(Vendor.VendorStatus status);
}
