package Monprojet.controllers;

import Monprojet.Salle;
import Monprojet.repositories.SalleRepository;
import Monprojet.services.CampusCapacityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salles")
@CrossOrigin(origins = "*")
public class SalleController {

    @Autowired private SalleRepository salleRepository;

    // LIRE (Déjà fait)
    @GetMapping
    public List<Salle> getAll() {
        return salleRepository.findAll();
    }

    // CRÉER
    @PostMapping
    public Salle create(@RequestBody Salle s) {
    	// On vérifie si la salle n'existe pas déjà pour éviter l'erreur de duplication
        if (salleRepository.existsById(s.getNumSalle())) {
            return null; // Ou gérez une erreur spécifique
        }
        // Si votre base exige un bâtiment, vous pouvez en forcer un par défaut ici pour le test
        return salleRepository.save(s);
    }
    @PutMapping("/{id}")
    public Salle update(@PathVariable String id, @RequestBody Salle s) {
        return salleRepository.findById(id).map(salle -> {
            salle.setCapacite(s.getCapacite()); // Utilise setCapacite (avec un 'e' à la fin)
            salle.setTypeS(s.getTypeS());       // Utilise setTypeS (le nom exact de ta variable)
            // Optionnel : tu peux aussi mettre à jour l'accessibilité ou l'étage ici
            return salleRepository.save(salle);
        }).orElse(null);
    }
    // SUPPRIMER
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        salleRepository.deleteById(id);
    }
    @Autowired private CampusCapacityService campusService;

    @GetMapping("/capacite/{nom}")
    public int getCapacite(@PathVariable String nom) {
        // Cette méthode appelle ton service de calcul (les 170 places)
        return campusService.getCapaciteTotaleCampus(nom);
    }
}