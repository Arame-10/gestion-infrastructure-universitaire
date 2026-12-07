package Monprojet.runner; 

import Monprojet.*; 
import Monprojet.repositories.*;
import Monprojet.services.ComposanteCapacityService;
import Monprojet.services.CampusCapacityService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class TdRunner implements CommandLineRunner {

    @Autowired private SalleRepository salleRepository;
    @Autowired private CampusRepository campusRepository;
    @Autowired private BatimentRepository batimentRepository;
    @Autowired private ComposanteRepository composanteRepository;
    @Autowired private ComposanteCapacityService composanteCapacityService;
    @Autowired private CampusCapacityService campusCapacityService;
    @Autowired private ExploiteRepository exploiteRepository;

    @Override
    
    public void run(String... args) throws Exception {
        System.out.println("\n============== DÉBUT DU TP SPRING BOOT ==============");
        
        // On sécurise l'exécution pour que le serveur ne s'arrête pas en cas de doublons
       
        
        System.out.println("\n============== TP TERMINÉ (Serveur prêt sur port 8080) ==============");
    }

    private void executerOperationsCrud() {
        System.out.println("--- 1. CRÉATION DE NOUVELLES ENTITÉS (TD1) ---");
        
        // 1. Créer le campus 'FDE Nimes' s'il n'existe pas
        Campus fdeNimes;
        if (!campusRepository.existsById("FDE Nimes")) {
            fdeNimes = new Campus("FDE Nimes", "Nimes");
            campusRepository.saveAndFlush(fdeNimes);
        } else {
            fdeNimes = campusRepository.findById("FDE Nimes").get();
        }
        
        // 2. Créer le bâtiment 'bt1 nimes' s'il n'existe pas
        Batiment bt1Nimes;
        if (!batimentRepository.existsById("bt1 nimes")) {
            bt1Nimes = new Batiment("bt1 nimes", 2024, fdeNimes);
            batimentRepository.saveAndFlush(bt1Nimes);
        } else {
            bt1Nimes = batimentRepository.findById("bt1 nimes").get();
        }
        
        // 3. Ajouter les salles NIM-A et NIM-B si elles n'existent pas
        if (!salleRepository.existsById("NIM-A")) {
            salleRepository.saveAndFlush(new Salle("NIM-A", 50, TypeSalle.sc, "Oui", "1", bt1Nimes));
        }
        if (!salleRepository.existsById("NIM-B")) {
            salleRepository.saveAndFlush(new Salle("NIM-B", 120, TypeSalle.amphi, "Non", "RDC", bt1Nimes));
        }

        // 4. Créer une composante FDS si elle n'existe pas
        Composante fds;
        if (!composanteRepository.existsById("FDS")) {
            fds = new Composante("FDS", "Faculté des Sciences", "Jean Responsable");
            composanteRepository.saveAndFlush(fds);
        } else {
            fds = composanteRepository.findById("FDS").get();
        }

        // 5. LIEN Exploite : C'est ici que l'erreur "Duplicate entry" arrivait
        try {
            // On tente l'insertion de la relation
            Exploite exploitation = new Exploite(bt1Nimes, fds);
            exploiteRepository.saveAndFlush(exploitation);
            System.out.println("-> Données de test insérées avec succès.");
        } catch (Exception e) {
            // Si MySQL dit que c'est un doublon, on attrape l'erreur et on continue
            System.out.println("-> Information : Les relations d'exploitation sont déjà à jour en base.");
        }
    }

    private void executerRequetesSpecifiques() {
        System.out.println("\n--- 2. RÉSULTATS DES REQUÊTES SPÉCIFIQUES (TD2) ---");
        
        List<Salle> toutesLesSalles = salleRepository.findAll();
        System.out.println("1. Nombre total de salles en base : " + toutesLesSalles.size());

        String campusCible = "FDE Nimes";
        int capCampus = campusCapacityService.getCapaciteTotaleCampus(campusCible);
        System.out.println("2. Capacité totale du campus '" + campusCible + "' : " + capCampus + " places.");
        
        String compCible = "FDS";
        int capComp = composanteCapacityService.getCapaciteTotaleComposante(compCible);
        System.out.println("4. Capacité totale gérée par la composante '" + compCible + "' : " + capComp + " places.");
    }
}