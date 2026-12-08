package com.vehicle_rental;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

@GetMapping("/")
public String home() {
    return "Welcome to Vehicle Rental Management System!";
}

}