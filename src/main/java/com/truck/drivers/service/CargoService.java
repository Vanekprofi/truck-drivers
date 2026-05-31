package com.truck.drivers.service;
import com.truck.drivers.entity.Cargo;
import com.truck.drivers.repository.CargoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service @Transactional
public class CargoService {
    @Autowired private CargoRepository repo;
    public List<Cargo> getAll() { return repo.findAll(); }
    public Cargo getById(Long id) { return repo.findById(id).orElseThrow(() -> new RuntimeException("Груз не найден")); }
    public Cargo save(Cargo c) { return repo.save(c); }
    public Cargo update(Long id, Cargo details) {
        Cargo c = getById(id);
        c.setDescription(details.getDescription()); c.setWeightTons(details.getWeightTons());
        c.setSender(details.getSender()); c.setReceiver(details.getReceiver());
        c.setType(details.getType()); c.setCargoStatus(details.getCargoStatus());
        return repo.save(c);
    }
    public void delete(Long id) { repo.deleteById(id); }
}