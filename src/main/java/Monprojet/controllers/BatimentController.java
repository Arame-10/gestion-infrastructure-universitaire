package Monprojet.controllers;

import Monprojet.Batiment;
import Monprojet.repositories.BatimentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/batiments")
@CrossOrigin(origins = "*") // INDISPENSABLE pour que le HTML puisse lire
public class BatimentController {

    @Autowired 
    private BatimentRepository batimentRepository;

    @GetMapping
    public List<Batiment> getAllBatiments() {
        return batimentRepository.findAll();
    }
}