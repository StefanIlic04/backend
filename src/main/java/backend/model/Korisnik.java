package backend.model;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "korisnik")
public class Korisnik {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String korisnickoIme;
    private String lozinka;
    private String email;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "korisnik_uloga",
        joinColumns = @JoinColumn(name = "korisnik_id"),
        inverseJoinColumns = @JoinColumn(name = "uloga_id")
    )
    private Set<Uloga> uloge;

    public Korisnik() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getKorisnickoIme() { return korisnickoIme; }
    public void setKorisnickoIme(String korisnickoIme) { this.korisnickoIme = korisnickoIme; }
    public String getLozinka() { return lozinka; }
    public void setLozinka(String lozinka) { this.lozinka = lozinka; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Set<Uloga> getUloge() { return uloge; }
    public void setUloge(Set<Uloga> uloge) { this.uloge = uloge; }
}