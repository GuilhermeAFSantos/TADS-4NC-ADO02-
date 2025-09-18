package com.example.carado2.controller;

import com.example.carado2.model.Car;
import com.example.carado2.service.CarService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping({"/", "/cars"})
public class CarWebController {

    private final CarService carService;

    public CarWebController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("car", new Car());
        model.addAttribute("cars", carService.findAll());
        return "index";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("car") Car car, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("cars", carService.findAll());
            return "index";
        }
        carService.save(car);
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("cars", carService.findAll());
        model.addAttribute("car", new Car());
        return "dashboard";
    }

    @PostMapping("/{id}/update")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("car") Car car, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("cars", carService.findAll());
            return "dashboard";
        }
        carService.update(id, car);
        return "redirect:/dashboard";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        carService.deleteById(id);
        return "redirect:/dashboard";
    }
}
