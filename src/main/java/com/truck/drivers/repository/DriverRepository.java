package com.truck.drivers.repository;

import com.truck.drivers.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    Driver findByLicenseNumber(String licenseNumber);
}