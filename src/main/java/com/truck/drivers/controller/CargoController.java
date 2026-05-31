package com.truck.drivers.controller;
import com.truck.drivers.entity.Cargo;
import com.truck.drivers.entity.enums.CargoStatus;
import com.truck.drivers.entity.enums.CargoType;
import com.truck.drivers.service.CargoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller @RequestMapping("/cargos")
public class CargoController {
    @Autowired private CargoService service;
    @GetMapping public String list(Model m) { m.addAttribute("cargos", service.getAll()); return "cargos/list"; }
    @GetMapping("/add") public String addForm(Model m) { m.addAttribute("cargo", new Cargo()); m.addAttribute("types", CargoType.values()); m.addAttribute("statuses", CargoStatus.values()); return "cargos/add"; }
    @PostMapping("/add") public String add(@Valid @ModelAttribute Cargo c, BindingResult r, RedirectAttributes ra) {
        if(r.hasErrors()) { ra.addFlashAttribute("error","Ошибка валидации"); return "redirect:/cargos/add"; }
        service.save(c); ra.addFlashAttribute("success","Груз добавлен"); return "redirect:/cargos";
    }
    @GetMapping("/edit/{id}") public String editForm(@PathVariable Long id, Model m) { m.addAttribute("cargo", service.getById(id)); m.addAttribute("types", CargoType.values()); m.addAttribute("statuses", CargoStatus.values()); return "cargos/edit"; }
    @PostMapping("/edit/{id}") public String update(@PathVariable Long id, @Valid @ModelAttribute Cargo c, BindingResult r, RedirectAttributes ra) {
        if(r.hasErrors()) { ra.addFlashAttribute("error","Ошибка валидации"); return "redirect:/cargos/edit/"+id; }
        service.update(id, c); ra.addFlashAttribute("success","Данные обновлены"); return "redirect:/cargos";
    }
    @PostMapping("/delete/{id}") public String delete(@PathVariable Long id, RedirectAttributes ra) {
        service.delete(id); ra.addFlashAttribute("success","Удалено"); return "redirect:/cargos";
    }
}