package Monprojet.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import Monprojet.Batiment;
// ...

public interface BatimentRepository extends JpaRepository<Batiment, String> {
    
    // Declarez la methode exactement comme utilisee dans le Service
    long countByCampusNomC(String nomC); 
    
    // Si la methode ci-dessus échoue, on utilise une requête JPQL explicite :
    /*
    @Query("SELECT COUNT(b) FROM Batiment b JOIN b.campus c WHERE c.nomC = :nomCampus")
    long countByCampusNomCJpql(@Param("nomCampus") String nomCampus);
    */
}
