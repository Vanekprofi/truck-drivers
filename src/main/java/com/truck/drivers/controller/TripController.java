package com.truck.drivers.controller;
import com.truck.drivers.entity.Trip;
import com.truck.drivers.entity.enums.TripStatus;
import com.truck.drivers.service.TripService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller @RequestMapping("/trips")
public class TripController {
    @Autowired private TripService service;
    @GetMapping public String list(Model m) { m.addAttribute("trips", service.getAll()); return "trips/list"; }
    @GetMapping("/add") public String addForm(Model m) {
        m.addAttribute("trip", new Trip());
        m.addAttribute("statuses", TripStatus.values());
        m.addAttribute("drivers", service.getDrivers());
        m.addAttribute("trucks", service.getTrucks());
        m.addAttribute("cargos", service.getCargos());
        m.addAttribute("routes", service.getRoutes());
        return "trips/add";
    }
    @PostMapping("/add") public String add(@Valid @ModelAttribute Trip t, BindingResult br, RedirectAttributes ra) {
        if(br.hasErrors()) { ra.addFlashAttribute("error","Ошибка валидации"); return "redirect:/trips/add"; }
        service.save(t); ra.addFlashAttribute("success","Рейс добавлен"); return "redirect:/trips";
    }
    @GetMapping("/edit/{id}") public String editForm(@PathVariable Long id, Model m) {
        m.addAttribute("trip", service.getById(id));
        m.addAttribute("statuses", TripStatus.values());
        m.addAttribute("drivers", service.getDrivers());
        m.addAttribute("trucks", service.getTrucks());
        m.addAttribute("cargos", service.getCargos());
        m.addAttribute("routes", service.getRoutes());
        return "trips/edit";
    }
    @PostMapping("/edit/{id}") public String update(@PathVariable Long id, @Valid @ModelAttribute Trip t, BindingResult br, RedirectAttributes ra) {
        if(br.hasErrors()) { ra.addFlashAttribute("error","Ошибка валидации"); return "redirect:/trips/edit/"+id; }
        service.update(id, t); ra.addFlashAttribute("success","Данные обновлены"); return "redirect:/trips";
    }
    @PostMapping("/delete/{id}") public String delete(@PathVariable Long id, RedirectAttributes ra) {
        service.delete(id); ra.addFlashAttribute("success","Удалено"); return "redirect:/trips";
    }
}   