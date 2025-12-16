package fr.sdv.b32526.biblio.bo;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "emprunt")
public class Emprunt implements java.io.Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;
    @Column(name = "DATE_DEBUT")
    private LocalDateTime dateDebut;
    @Column(name = "DATE_FIN")
    private LocalDateTime dateFin;
    @Column(name = "DELAI")
    private int delai;
    @ManyToOne
    @JoinColumn(name = "ID_CLIENT")
    private Client client;
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "COMPO",
            joinColumns = @JoinColumn(name = "ID_EMP", referencedColumnName = "ID"),
            inverseJoinColumns = @JoinColumn(name = "ID_LIV", referencedColumnName = "ID")
    )
    private Set<Livre> livres;

    {
        livres = new HashSet<>();
    }
    public Emprunt() {
    }

    public Emprunt(LocalDateTime dateDebut, LocalDateTime dateFin, int delai) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.delai = delai;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDateTime getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDateTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDateTime getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDateTime dateFin) {
        this.dateFin = dateFin;
    }

    public int getDelai() {
        return delai;
    }

    public void setDelai(int delai) {
        this.delai = delai;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        if (this.client != null) {
            this.client.getEmprunts().remove(this);
        }
        this.client = client;
        if (this.client != null) {
            this.client.getEmprunts().add(this);
        }
    }
    //Méthodes utilitaires pour synchroniser vos data en mémoire
    public void addLivre(Livre livre) {
        if (livre != null) {
            this.livres.add(livre);
            livre.getEmprunts().add(this);
        }
    }
    public void removeLivre(Livre livre) {
        if (livre != null) {
            this.livres.remove(livre);
            livre.getEmprunts().remove(this);
        }
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Emprunt{");
        sb.append("id=").append(id);
        sb.append(", dateDebut=").append(dateDebut);
        sb.append(", dateFin=").append(dateFin);
        sb.append(", delai=").append(delai);
        sb.append(", livre=").append(client);
        sb.append('}');
        return sb.toString();
    }
}
