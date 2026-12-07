package Monprojet;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "Composante")
public class Composante {

    @Id
    private String acronyme;

    private String nom;

    private String responsable;

    // --- On supprime le @ManyToMany qui faisait planter l'application ---
    // La relation est désormais gérée par la classe Exploite
    
    // Constructeur par défaut obligatoire pour JPA
    public Composante() {}

    public Composante(String acronyme, String nom, String responsable) {
        this.acronyme = acronyme;
        this.nom = nom;
        this.responsable = responsable;
    }
    
    // --- GETTERS ET SETTERS ---

    public String getAcronyme() { 
        return acronyme; 
    }

    public void setAcronyme(String acronyme) { 
        this.acronyme = acronyme; 
    }

    public String getNom() { 
        return nom; 
    }

    public void setNom(String nom) { 
        this.nom = nom; 
    }

    public String getResponsable() { 
        return responsable; 
    }

    public void setResponsable(String responsable) { 
        this.responsable = responsable; 
    }
}