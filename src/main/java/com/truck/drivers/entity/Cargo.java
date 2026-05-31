package com.truck.drivers.entity;
import com.truck.drivers.entity.enums.CargoStatus;
import com.truck.drivers.entity.enums.CargoType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

@Entity @Table(name = "Cargos", schema = "truck_drivers", uniqueConstraints = @UniqueConstraint(columnNames = {"description", "sender"}))
public class Cargo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank @Column(name = "description", nullable = false, length = 50) private String description;
    @Positive @Column(name = "weight_tons", nullable = false, precision = 10, scale = 0) private BigDecimal weightTons;
    @NotBlank @Column(name = "sender", nullable = false, length = 100) private String sender;
    @NotBlank @Column(name = "receiver", nullable = false, length = 100) private String receiver;
    @Enumerated(EnumType.STRING) @Column(name = "type", columnDefinition = "Cargo_types") private CargoType type;
    @Enumerated(EnumType.STRING) @Column(name = "cargo_status", columnDefinition = "Cargo_statuses") private CargoStatus cargoStatus;

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getDescription() { return description; } public void setDescription(String d) { this.description = d; }
    public BigDecimal getWeightTons() { return weightTons; } public void setWeightTons(BigDecimal w) { this.weightTons = w; }
    public String getSender() { return sender; } public void setSender(String s) { this.sender = s; }
    public String getReceiver() { return receiver; } public void setReceiver(String r) { this.receiver = r; }
    public CargoType getType() { return type; } public void setType(CargoType t) { this.type = t; }
    public CargoStatus getCargoStatus() { return cargoStatus; } public void setCargoStatus(CargoStatus s) { this.cargoStatus = s; }
}