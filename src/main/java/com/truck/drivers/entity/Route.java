package com.truck.drivers.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity @Table(name = "Routes", schema = "truck_drivers", uniqueConstraints = @UniqueConstraint(columnNames = {"origin", "destination"}))
public class Route {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank @Column(name = "origin", nullable = false, length = 50) private String origin;
    @NotBlank @Column(name = "destination", nullable = false, length = 50) private String destination;

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getOrigin() { return origin; } public void setOrigin(String o) { this.origin = o; }
    public String getDestination() { return destination; } public void setDestination(String d) { this.destination = d; }
}