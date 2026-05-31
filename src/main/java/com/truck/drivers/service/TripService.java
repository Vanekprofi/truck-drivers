package com.truck.drivers.service;
import com.truck.drivers.entity.*;
import com.truck.drivers.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service @Transactional
public class TripService {
    @Autowired private TripRepository tripRepo;
    @Autowired private DriverRepository driverRepo;
    @Autowired private TruckRepository truckRepo;
    @Autowired private CargoRepository cargoRepo;
    @Autowired private RouteRepository routeRepo;

    public List<Trip> getAll() {
        List<Trip> trips = tripRepo.findAll();
        trips.forEach(this::resolveRelated);
        return trips;
    }
    public Trip getById(Long id) {
        Trip t = tripRepo.findById(id).orElseThrow(() -> new RuntimeException("Рейс не найден"));
        resolveRelated(t); return t;
    }
    public Trip save(Trip t) { return tripRepo.save(t); }
    public Trip update(Long id, Trip details) {
        Trip t = getById(id);
        t.setDriverId(details.getDriverId()); t.setTruckId(details.getTruckId());
        t.setCargoId(details.getCargoId()); t.setRouteId(details.getRouteId());
        t.setDepartureDate(details.getDepartureDate()); t.setDepartureDateActual(details.getDepartureDateActual());
        t.setArrivalDate(details.getArrivalDate()); t.setArrivalDateActual(details.getArrivalDateActual());
        t.setTripStatus(details.getTripStatus());
        return tripRepo.save(t);
    }
    public void delete(Long id) { tripRepo.deleteById(id); }
    
    // Вспомогательные методы для dropdown-списков
    public List<Driver> getDrivers() { return driverRepo.findAll(); }
    public List<Truck> getTrucks() { return truckRepo.findAll(); }
    public List<Cargo> getCargos() { return cargoRepo.findAll(); }
    public List<Route> getRoutes() { return routeRepo.findAll(); }

    private void resolveRelated(Trip t) {
        t.setDriver(driverRepo.findById(t.getDriverId()).orElse(null));
        t.setTruck(truckRepo.findById(t.getTruckId()).orElse(null));
        t.setCargo(cargoRepo.findById(t.getCargoId()).orElse(null));
        t.setRoute(routeRepo.findById(t.getRouteId()).orElse(null));
    }
}