package com.truck.drivers.entity;
import com.truck.drivers.entity.enums.DriverStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;

@Entity @Table(name = "Drivers", schema = "truck_drivers")
public class Driver {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank @Column(name = "surname", nullable = false, length = 50) private String surname;
    @NotBlank @Column(name = "name", nullable = false, length = 50) private String name;
    @Column(name = "middle_name", length = 50) private String middleName;
    @Column(name = "birth_date") private LocalDate birthDate;
    @NotBlank @Pattern(regexp = "^\\d{11}$", message = "11 цифр") @Column(name = "phone_number", nullable = false, length = 11) private String phoneNumber;
    @NotBlank @Column(name = "license_number", nullable = false, length = 30, unique = true) private String licenseNumber;
    @Enumerated(EnumType.STRING) @Column(name = "driver_status", columnDefinition = "Driver_statuses") private DriverStatus driverStatus;

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getSurname() { return surname; } public void setSurname(String surname) { this.surname = surname; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getMiddleName() { return middleName; } public void setMiddleName(String m) { this.middleName = m; }
    public LocalDate getBirthDate() { return birthDate; } public void setBirthDate(LocalDate d) { this.birthDate = d; }
    public String getPhoneNumber() { return phoneNumber; } public void setPhoneNumber(String p) { this.phoneNumber = p; }
    public String getLicenseNumber() { return licenseNumber; } public void setLicenseNumber(String l) { this.licenseNumber = l; }
    public DriverStatus getDriverStatus() { return driverStatus; } public void setDriverStatus(DriverStatus s) { this.driverStatus = s; }
}