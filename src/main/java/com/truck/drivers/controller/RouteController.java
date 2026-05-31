package com.truck.drivers.controller;
import com.truck.drivers.entity.Route;
import com.truck.drivers.service.RouteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller @RequestMapping("/routes")
public class RouteController {
    @Autowired private RouteService service;
    @GetMapping public String list(Model m) { m.addAttribute("routes", service.getAll()); return "routes/list"; }
    @GetMapping("/add") public String addForm(Model m) { m.addAttribute("route", new Route()); return "routes/add"; }
    @PostMapping("/add") public String add(@Valid @ModelAttribute Route r, BindingResult br, RedirectAttributes ra) {
        if(br.hasErrors()) { ra.addFlashAttribute("error","Ошибка валидации"); return "redirect:/routes/add"; }
        service.save(r); ra.addFlashAttribute("success","Маршрут добавлен"); return "redirect:/routes";
    }
    @GetMapping("/edit/{id}") public String editForm(@PathVariable Long id, Model m) { m.addAttribute("route", service.getById(id)); return "routes/edit"; }
    @PostMapping("/edit/{id}") public String update(@PathVariable Long id, @Valid @ModelAttribute Route r, BindingResult br, RedirectAttributes ra) {
        if(br.hasErrors()) { ra.addFlashAttribute("error","Ошибка валидации"); return "redirect:/routes/edit/"+id; }
        service.update(id, r); ra.addFlashAttribute("success","Данные обновлены"); return "redirect:/routes";
    }
    @PostMapping("/delete/{id}") public String delete(@PathVariable Long id, RedirectAttributes ra) {
        service.delete(id); ra.addFlashAttribute("success","Удалено"); return "redirect:/routes";
    }
}