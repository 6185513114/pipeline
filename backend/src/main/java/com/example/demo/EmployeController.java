package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeController {
    @GetMapping("/employe")
    public Employe getEmploye(){
        return new Employe("Dupont", 2500.0f);
    }
}
