package Monprojet.services;

import Monprojet.repositories.CampusRepository;
import Monprojet.repositories.BatimentRepository;
import Monprojet.repositories.SalleRepository;
import Monprojet.Salle; 
import Monprojet.TypeSalle; // Assurez-vous d'importer l'Enum TypeSalle

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CampusCapacityService {
    
    @Autowired
    private CampusRepository campusRepository;
    
    @Autowired
    private BatimentRepository batimentRepository;
    
    @Autowired
    private SalleRepository salleRepository;

    // --- Q1: Compter les bâtiments d'un campus ---
    public long countBatimentsByCampus(String nomCampus) {
        return batimentRepository.countByCampusNomC(nomCampus); 
    }
    
    // --- Q1: Compter les salles d'un campus ---
    public long countSallesByCampus(String nomCampus) {
        return salleRepository.countByBatiment_Campus_NomC(nomCampus); 
    }

    // --- Q2: Salles TD spécifiques à Montpellier ---
    public List<Salle> findAccessibleTDSallesInMontpellier() {
        return salleRepository.findTDAccessibleByVilleAndCapaciteLessThan("Montpellier", 40);
    }

    // --- Q4: Capacité totale d'un campus ---
    public int getCapaciteTotaleCampus(String nomCampus) {
        Integer capacite = salleRepository.sumCapaciteByBatimentCampusNomC(nomCampus);
        return (capacite != null) ? capacite : 0;
    }
    
    // --- Q5 & Q6: Nombre de groupes ---
    public int getNombreGroupes(String nomCampus, int tailleGroupeMin) {
        if (tailleGroupeMin <= 0) return 0; // Sécurité division par zéro
        int capaciteTotale = getCapaciteTotaleCampus(nomCampus);
        return capaciteTotale / tailleGroupeMin; 
    } 

    // --- Q3: Lister les amphis d'au moins 80 places à Triolet ---
    // J'ai créé la méthode "findAmphisTriolet" qui manquait
    public List<Salle> findAmphisTriolet() {
        return salleRepository.findByTypeSAndCapaciteGreaterThanEqualAndBatiment_Campus_NomC(
                TypeSalle.amphi, 80, "Triolet");
    }
}