package Monprojet.controllers;

import Monprojet.Composante;
import Monprojet.repositories.BatimentRepository;
import Monprojet.repositories.ComposanteRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/composantes")
@CrossOrigin(origins = "*")
public class ComposanteController {
    @Autowired private ComposanteRepository composanteRepository;
    @GetMapping public List<Composante> getAll() { return composanteRepository.findAll(); }
}