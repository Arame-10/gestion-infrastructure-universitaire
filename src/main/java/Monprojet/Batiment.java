package Monprojet;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
@Table(name = "Batiment")
public class Batiment {

    @Id
    @Column(name = "codeB")
    private String codeB;

    @Column(name = "anneeC")
    private int anneeC;

    @ManyToOne
    @JoinColumn(name = "campus")
    private Campus campus;

    // IMPORTANT : @JsonIgnore évite la boucle infinie lors de l'affichage JSON
    @OneToMany(mappedBy = "batiment", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Salle> salles;

    // --- CONSTRUCTEURS ---
    public Batiment() {}

    public Batiment(String codeB, int anneeC, Campus campus) {
        this.codeB = codeB;
        this.anneeC = anneeC;
        this.campus = campus;
    }

    // --- GETTERS ---
    public String getCodeB() { return codeB; }
    public int getAnneeC() { return anneeC; }
    public Campus getCampus() { return campus; }
    public List<Salle> getSalles() { return salles; }

    // --- SETTERS ---
    public void setCodeB(String codeB) { this.codeB = codeB; }
    public void setAnneeC(int anneeC) { this.anneeC = anneeC; }
    public void setCampus(Campus campus) { this.campus = campus; }
    public void setSalles(List<Salle> salles) { this.salles = salles; }
}