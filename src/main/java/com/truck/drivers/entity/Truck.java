package com.truck.drivers.entity;
import com.truck.drivers.entity.enums.TruckStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

@Entity @Table(name = "Trucks", schema = "truck_drivers")
public class Truck {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank @Column(name = "brand", nullable = false, length = 50) private String brand;
    @NotBlank @Column(name = "model", nullable = false, length = 50) private String model;
    @Column(name = "year") private Integer year;
    @Positive @Column(name = "capasity_tons", nullable = false, precision = 10, scale = 0) private BigDecimal capacityTons;
    @NotBlank @Column(name = "plate_number", nullable = false, length = 20, unique = true) private String plateNumber;
    @Enumerated(EnumType.STRING) @Column(name = "truck_status", columnDefinition = "Truck_statuses") private TruckStatus truckStatus;

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getBrand() { return brand; } public void setBrand(String b) { this.brand = b; }
    public String getModel() { return model; } public void setModel(String m) { this.model = m; }
    public Integer getYear() { return year; } public void setYear(Integer y) { this.year = y; }
    public BigDecimal getCapacityTons() { return capacityTons; } public void setCapacityTons(BigDecimal c) { this.capacityTons = c; }
    public String getPlateNumber() { return plateNumber; } public void setPlateNumber(String p) { this.plateNumber = p; }
    public TruckStatus getTruckStatus() { return truckStatus; } public void setTruckStatus(TruckStatus s) { this.truckStatus = s; }
}