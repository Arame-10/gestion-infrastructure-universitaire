package Monprojet;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "Campus")
public class Campus {

    @Id
    private String nomC;

    private String ville;

    // Relation 1:N vers Batiment
    @OneToMany(mappedBy = "campus") 
    private Set<Batiment> batiments;

    // Constructeur par defaut requis par JPA
    public Campus() {}

    public Campus(String nomC, String ville) {
        this.nomC = nomC;
        this.ville = ville;
    }

    // --- Getters et Setters ---
    public String getNomC() { return nomC; }
    public String getVille() { return ville; }
}