package Monprojet.repositories;

import Monprojet.Composante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComposanteRepository extends JpaRepository<Composante, String> {
    // Supprime la méthode countBatimentsExploitedByAcronyme qui causait l'erreur
}