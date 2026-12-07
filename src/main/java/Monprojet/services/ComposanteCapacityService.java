package Monprojet.services;

import Monprojet.Composante;
import Monprojet.Batiment;
import Monprojet.Salle;
import Monprojet.repositories.ComposanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
public class ComposanteCapacityService {

    @Autowired
    private ComposanteRepository composanteRepository;

    /**
     * Calcule la capacité totale (places assises) gérée par une composante[cite: 95, 120].
     * Parcourt tous les bâtiments exploités par la composante[cite: 6, 13, 138].
     */
    @Transactional(readOnly = true)
    public int getCapaciteTotaleComposante(String acronyme) {
        // 1. Récupérer la composante par son acronyme (Id) [cite: 21, 63]
        Composante comp = composanteRepository.findById(acronyme).orElse(null);
        
        if (comp == null || comp.getBatiments() == null) {
            return 0;
        }

        // 2. Navigation : Composante -> Batiments (exploite) -> Salles (accueille) [cite: 5, 6, 19]
        // On additionne la capacité de chaque salle [cite: 26, 145]
        return comp.getBatiments().stream()
                   .flatMap(batiment -> batiment.getSalles().stream())
                   .mapToInt(Salle::getCapacite)
                   .sum();
    }

    /**
     * Retourne le nombre de bâtiments exploités par la composante[cite: 6, 48].
     */
    public int countBatimentsExploites(String acronyme) {
        Composante comp = composanteRepository.findById(acronyme).orElse(null);
        return (comp != null && comp.getBatiments() != null) ? comp.getBatiments().size() : 0;
    }
}