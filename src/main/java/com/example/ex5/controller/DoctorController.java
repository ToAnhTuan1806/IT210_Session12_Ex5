package com.example.ex5.controller;

import com.example.ex5.model.Doctor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class DoctorController {

    private List<Doctor> doctors = new ArrayList<>();

    @GetMapping("/")
    public String list(Model model) {
        model.addAttribute("doctors", doctors);
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Doctor doctor) {
        doctors.add(doctor);
        return "redirect:/";
    }

    @GetMapping("/search")
    public String search(@RequestParam String phone, Model model) {
        List<Doctor> result = doctors.stream()
                .filter(d -> d.getPhone().equals(phone))
                .toList();
        model.addAttribute("doctors", result);
        return "list";
    }
}
