package backend.model;

import jakarta.persistence.*;

@Entity
public class Proizvod {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String naziv;
    private double cena;
    
    @Column(length = 1000)
    private String slikaUrl;

    @ManyToOne
    @JoinColumn(name = "kategorija_id")
    private Kategorija kategorija;

    public Proizvod() {}

    public Proizvod(String naziv, double cena, String slikaUrl, Kategorija kategorija) {
        this.naziv = naziv;
        this.cena = cena;
        this.slikaUrl = slikaUrl;
        this.kategorija = kategorija;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }
    public double getCena() { return cena; }
    public void setCena(double cena) { this.cena = cena; }
    public String getSlikaUrl() { return slikaUrl; }
    public void setSlikaUrl(String slikaUrl) { this.slikaUrl = slikaUrl; }
    public Kategorija getKategorija() { return kategorija; }
    public void setKategorija(Kategorija kategorija) { this.kategorija = kategorija; }
}