package ma.projet.classes;


import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Assurance")
public class Assurance {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private Double montant;

    @Column(nullable = false)
    private String couverture;


    @OneToMany(mappedBy = "assurance", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Contrat> contrats = new ArrayList<>();

    public Assurance() {
    }

    public Assurance(String type, Double montant, String couverture) {
        this.type = type;
        this.montant = montant;
        this.couverture = couverture;
    }

    public void addContrat(Contrat contrat) {
        contrats.add(contrat);
        contrat.setAssurance(this);
    }

    public void removeContrat(Contrat contrat) {
        contrats.remove(contrat);
        contrat.setAssurance(null);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public String getCouverture() {
        return couverture;
    }

    public void setCouverture(String couverture) {
        this.couverture = couverture;
    }

    public List<Contrat> getContrats() {
        return contrats;
    }

    public void setContrats(List<Contrat> contrats) {
        this.contrats = contrats;
    }

    @Override
    public String toString() {
        return "Assurance{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", montant=" + montant +
                ", couverture='" + couverture + '\'' +
                '}';
    }
}
