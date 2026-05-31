package com.truck.drivers.entity;
import com.truck.drivers.entity.enums.TripStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity @Table(name = "Trips", schema = "truck_drivers")
public class Trip {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotNull @Column(name = "driver_id", nullable = false) private Long driverId;
    @NotNull @Column(name = "truck_id", nullable = false) private Long truckId;
    @NotNull @Column(name = "cargo_id", nullable = false) private Long cargoId;
    @NotNull @Column(name = "route_id", nullable = false) private Long routeId;
    @NotNull @Column(name = "departure_date", nullable = false) private LocalDate departureDate;
    @Column(name = "departure_date_actual") private LocalDate departureDateActual;
    @NotNull @Column(name = "arrival_date", nullable = false) private LocalDate arrivalDate;
    @Column(name = "arrival_date_actual") private LocalDate arrivalDateActual;
    @Enumerated(EnumType.STRING) @Column(name = "trip_status", columnDefinition = "Trip_statuses") private TripStatus tripStatus;
    
    @Transient private Driver driver;
    @Transient private Truck truck;
    @Transient private Cargo cargo;
    @Transient private Route route;

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Long getDriverId() { return driverId; } public void setDriverId(Long d) { this.driverId = d; }
    public Long getTruckId() { return truckId; } public void setTruckId(Long t) { this.truckId = t; }
    public Long getCargoId() { return cargoId; } public void setCargoId(Long c) { this.cargoId = c; }
    public Long getRouteId() { return routeId; } public void setRouteId(Long r) { this.routeId = r; }
    public LocalDate getDepartureDate() { return departureDate; } public void setDepartureDate(LocalDate d) { this.departureDate = d; }
    public LocalDate getDepartureDateActual() { return departureDateActual; } public void setDepartureDateActual(LocalDate d) { this.departureDateActual = d; }
    public LocalDate getArrivalDate() { return arrivalDate; } public void setArrivalDate(LocalDate a) { this.arrivalDate = a; }
    public LocalDate getArrivalDateActual() { return arrivalDateActual; } public void setArrivalDateActual(LocalDate a) { this.arrivalDateActual = a; }
    public TripStatus getTripStatus() { return tripStatus; } public void setTripStatus(TripStatus s) { this.tripStatus = s; }
    public Driver getDriver() { return driver; } public void setDriver(Driver d) { this.driver = d; }
    public Truck getTruck() { return truck; } public void setTruck(Truck t) { this.truck = t; }
    public Cargo getCargo() { return cargo; } public void setCargo(Cargo c) { this.cargo = c; }
    public Route getRoute() { return route; } public void setRoute(Route r) { this.route = r; }
}