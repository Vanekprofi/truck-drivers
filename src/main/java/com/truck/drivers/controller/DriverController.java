package com.truck.drivers.controller;

import com.truck.drivers.entity.Driver;
import com.truck.drivers.entity.enums.DriverStatus;
import com.truck.drivers.service.DriverService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/drivers")
public class DriverController {
    
    @Autowired
    private DriverService driverService;
    
    @GetMapping
    public String listDrivers(Model model) {
        model.addAttribute("drivers", driverService.getAllDrivers());
        return "drivers/list";
    }
    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("driver", new Driver());
        model.addAttribute("statuses", DriverStatus.values());
        return "drivers/add";
    }
    
    @PostMapping("/add")
    public String addDriver(@Valid @ModelAttribute("driver") Driver driver,
                           BindingResult result,
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Ошибка валидации данных");
            return "redirect:/drivers/add";
        }
        driverService.saveDriver(driver);
        redirectAttributes.addFlashAttribute("success", "Водитель успешно добавлен");
        return "redirect:/drivers";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("driver", driverService.getDriverById(id));
        model.addAttribute("statuses", DriverStatus.values());
        return "drivers/edit";
    }
    
    @PostMapping("/edit/{id}")
    public String updateDriver(@PathVariable Long id,
                              @Valid @ModelAttribute("driver") Driver driver,
                              BindingResult result,
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Ошибка валидации данных");
            return "redirect:/drivers/edit/" + id;
        }
        driverService.updateDriver(id, driver);
        redirectAttributes.addFlashAttribute("success", "Данные обновлены");
        return "redirect:/drivers";
    }
    
    @PostMapping("/delete/{id}")
    public String deleteDriver(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            driverService.deleteDriver(id);
            redirectAttributes.addFlashAttribute("success", "Водитель удалён");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при удалении: " + e.getMessage());
        }
        return "redirect:/drivers";
    }
}