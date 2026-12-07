package Monprojet.repositories;

import Monprojet.Salle;
import Monprojet.TypeSalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface SalleRepository extends JpaRepository<Salle, String> {

    // --- REQUÊTES DU TD1 (Accès de base) ---

    // Q2: Retourner toutes les salles de td situées dans le bâtiment 36 [cite: 69]
    List<Salle> findByTypeSAndBatimentCodeB(TypeSalle typeS, String codeB);

    // Q3: Retourner les salles localisées dans un bâtiment (code passé en paramètre) [cite: 70]
    List<Salle> findByBatimentCodeB(String codeB);

    // Q4: Retourner toutes les salles d'un campus (nom en paramètre) [cite: 71]
    List<Salle> findByBatiment_Campus_NomC(String nomC);

    // Q5: Retourner le nombre de salles par bâtiment [cite: 72]
    @Query("SELECT s.batiment.codeB, COUNT(s) FROM Salle s GROUP BY s.batiment.codeB")
    List<Object[]> countSallesByBatiment();

    // Q6: Retourner le nombre de salles par type de salle [cite: 73]
    @Query("SELECT s.typeS, COUNT(s) FROM Salle s GROUP BY s.typeS")
    List<Object[]> countSallesByType();


    // --- REQUÊTES DU TD2 (Logique Métier / Campus Capacity) ---

    // Q1: Compter les salles d'un campus (pour le service de comptage) [cite: 92]
    long countByBatiment_Campus_NomC(String nomC);

    // Q2: Salles TD < 40 places, accessibles, à Montpellier [cite: 93]
    @Query("SELECT s FROM Salle s JOIN s.batiment b JOIN b.campus c " +
           "WHERE s.typeS = 'td' AND s.capacite < :maxCapacite " +
           "AND s.accessibilite = 'oui' AND c.ville = :ville")
    List<Salle> findTDAccessibleByVilleAndCapaciteLessThan(
            @Param("ville") String ville, 
            @Param("maxCapacite") int maxCapacite);

    // Q3: Lister les amphis d'au moins 80 places sur le campus de Triolet [cite: 94]
    List<Salle> findByTypeSAndCapaciteGreaterThanEqualAndBatiment_Campus_NomC(
            TypeSalle typeS, int minCapacite, String nomC);

    // Q4: Somme de la capacité (places assises) d'un campus [cite: 95, 111]
    @Query("SELECT SUM(s.capacite) FROM Salle s JOIN s.batiment b JOIN b.campus c WHERE c.nomC = :nomCampus")
    Integer sumCapaciteByBatimentCampusNomC(@Param("nomCampus") String nomCampus);

    // Q4 Bis: Somme de la capacité pour un bâtiment spécifique [cite: 95]
    @Query("SELECT SUM(s.capacite) FROM Salle s WHERE s.batiment.codeB = :codeB")
    Integer sumCapaciteByBatiment(@Param("codeB") String codeB);
}