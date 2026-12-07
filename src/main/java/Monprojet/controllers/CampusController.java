package Monprojet.controllers;

import Monprojet.Campus;
import Monprojet.repositories.CampusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/campus")
@CrossOrigin(origins = "*") // Permet au HTML de lire les données
public class CampusController {

    @Autowired
    private CampusRepository campusRepository;

    @GetMapping
    public List<Campus> getAllCampus() {
        return campusRepository.findAll();
    }
}