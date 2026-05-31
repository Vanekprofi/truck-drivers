package com.truck.drivers.service;
import com.truck.drivers.entity.Route;
import com.truck.drivers.repository.RouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service @Transactional
public class RouteService {
    @Autowired private RouteRepository repo;
    public List<Route> getAll() { return repo.findAll(); }
    public Route getById(Long id) { return repo.findById(id).orElseThrow(() -> new RuntimeException("Маршрут не найден")); }
    public Route save(Route r) { return repo.save(r); }
    public Route update(Long id, Route details) {
        Route r = getById(id);
        r.setOrigin(details.getOrigin()); r.setDestination(details.getDestination());
        return repo.save(r);
    }
    public void delete(Long id) { repo.deleteById(id); }
}