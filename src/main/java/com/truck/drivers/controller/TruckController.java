package com.truck.drivers.controller;
import com.truck.drivers.entity.Truck;
import com.truck.drivers.entity.enums.TruckStatus;
import com.truck.drivers.service.TruckService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller @RequestMapping("/trucks")
public class TruckController {
    @Autowired private TruckService service;
    @GetMapping public String list(Model m) { m.addAttribute("trucks", service.getAll()); return "trucks/list"; }
    @GetMapping("/add") public String addForm(Model m) { m.addAttribute("truck", new Truck()); m.addAttribute("statuses", TruckStatus.values()); return "trucks/add"; }
    @PostMapping("/add") public String add(@Valid @ModelAttribute Truck t, BindingResult r, RedirectAttributes ra) {
        if(r.hasErrors()) { ra.addFlashAttribute("error","Ошибка валидации"); return "redirect:/trucks/add"; }
        service.save(t); ra.addFlashAttribute("success","Грузовик добавлен"); return "redirect:/trucks";
    }
    @GetMapping("/edit/{id}") public String editForm(@PathVariable Long id, Model m) { m.addAttribute("truck", service.getById(id)); m.addAttribute("statuses", TruckStatus.values()); return "trucks/edit"; }
    @PostMapping("/edit/{id}") public String update(@PathVariable Long id, @Valid @ModelAttribute Truck t, BindingResult r, RedirectAttributes ra) {
        if(r.hasErrors()) { ra.addFlashAttribute("error","Ошибка валидации"); return "redirect:/trucks/edit/"+id; }
        service.update(id, t); ra.addFlashAttribute("success","Данные обновлены"); return "redirect:/trucks";
    }
    @PostMapping("/delete/{id}") public String delete(@PathVariable Long id, RedirectAttributes ra) {
        service.delete(id); ra.addFlashAttribute("success","Удалено"); return "redirect:/trucks";
    }
}