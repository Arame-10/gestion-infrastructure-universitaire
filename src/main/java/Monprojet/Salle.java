package Monprojet;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "Salle")
public class Salle {

    @Id
    @Column(name = "numS") 
    private String numSalle;

    private int capacite;

    @Enumerated(EnumType.STRING)
    @Column(name = "typeS")
    private TypeSalle typeS;

    @Column(name = "acces") 
    private String accessibilite;

    private String etage;

    // L'annotation @JsonIgnore coupe la boucle infinie Salle -> Batiment -> Salle
    @ManyToOne
    @JoinColumn(name = "batiment") 
    @JsonIgnore
    private Batiment batiment;

    // --- CONSTRUCTEURS ---
    public Salle() {}

    public Salle(String numSalle, int capacite, TypeSalle typeS, String accessibilite, String etage, Batiment batiment) {
        this.numSalle = numSalle;
        this.capacite = capacite;
        this.typeS = typeS;
        this.accessibilite = accessibilite;
        this.etage = etage;
        this.batiment = batiment;
    }

    // --- GETTERS ---
    public String getNumSalle() { return numSalle; }
    public int getCapacite() { return capacite; }
    public TypeSalle getTypeS() { return typeS; }
    public String getAccessibilite() { return accessibilite; }
    public String getEtage() { return etage; }
    public Batiment getBatiment() { return batiment; }

    // --- SETTERS (Indispensables pour le fonctionnement du Controller) ---
    public void setNumSalle(String numSalle) { this.numSalle = numSalle; }
    public void setCapacite(int capacite) { this.capacite = capacite; }
    public void setTypeS(TypeSalle typeS) { this.typeS = typeS; }
    public void setAccessibilite(String accessibilite) { this.accessibilite = accessibilite; }
    public void setEtage(String etage) { this.etage = etage; }
    public void setBatiment(Batiment batiment) { this.batiment = batiment; }
}