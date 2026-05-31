package com.truck.drivers.service;

import com.truck.drivers.entity.Driver;
import com.truck.drivers.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class DriverService {
    
    @Autowired
    private DriverRepository driverRepository;
    
    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }
    
    public Driver getDriverById(Long id) {
        return driverRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Водитель не найден: " + id));
    }
    
    public Driver saveDriver(Driver driver) {
        return driverRepository.save(driver);
    }
    
    public void deleteDriver(Long id) {
        driverRepository.deleteById(id);
    }
    
    public Driver updateDriver(Long id, Driver driverDetails) {
        Driver driver = getDriverById(id);
        driver.setSurname(driverDetails.getSurname());
        driver.setName(driverDetails.getName());
        driver.setMiddleName(driverDetails.getMiddleName());
        driver.setBirthDate(driverDetails.getBirthDate());
        driver.setPhoneNumber(driverDetails.getPhoneNumber());
        driver.setLicenseNumber(driverDetails.getLicenseNumber());
        driver.setDriverStatus(driverDetails.getDriverStatus());
        return driverRepository.save(driver);
    }
}