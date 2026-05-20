package backend.model;

import jakarta.persistence.*;

@Entity
public class Narudzbina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String opisIgracaka; 
    private double ukupnaCena;

    @ManyToOne
    @JoinColumn(name = "korisnik_id")
    private Korisnik korisnik;

    public Narudzbina() {}

    public Narudzbina(String opisIgracaka, double ukupnaCena, Korisnik korisnik) {
        this.opisIgracaka = opisIgracaka;
        this.ukupnaCena = ukupnaCena;
        this.korisnik = korisnik;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getOpisIgracaka() { return opisIgracaka; }
    public void setOpisIgracaka(String opisIgracaka) { this.opisIgracaka = opisIgracaka; }
    public double getUkupnaCena() { return ukupnaCena; }
    public void setUkupnaCena(double ukupnaCena) { this.ukupnaCena = ukupnaCena; }
    public Korisnik getKorisnik() { return korisnik; }
    public void setKorisnik(Korisnik korisnik) { this.korisnik = korisnik; }
}