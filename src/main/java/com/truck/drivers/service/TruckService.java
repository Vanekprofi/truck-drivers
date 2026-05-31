package com.truck.drivers.service;
import com.truck.drivers.entity.Truck;
import com.truck.drivers.repository.TruckRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class TruckService {
    @Autowired private TruckRepository repo;
    public List<Truck> getAll() { return repo.findAll(); }
    public Truck getById(Long id) { return repo.findById(id).orElseThrow(() -> new RuntimeException("Грузовик не найден")); }
    public Truck save(Truck t) { return repo.save(t); }
    public Truck update(Long id, Truck details) {
        Truck t = getById(id);
        t.setBrand(details.getBrand()); t.setModel(details.getModel());
        t.setYear(details.getYear()); t.setCapacityTons(details.getCapacityTons());
        t.setPlateNumber(details.getPlateNumber()); t.setTruckStatus(details.getTruckStatus());
        return repo.save(t);
    }
    public void delete(Long id) { repo.deleteById(id); }
}