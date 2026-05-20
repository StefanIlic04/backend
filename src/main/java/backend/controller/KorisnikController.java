package backend.controller;

import backend.model.Korisnik;
import backend.repository.KorisnikRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/korisnici")
public class KorisnikController {

    @Autowired
    private KorisnikRepository repo;

    @GetMapping
    public List<Korisnik> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{username}")
    public Korisnik getByUsername(@PathVariable String username) {
        return repo.findByKorisnickoIme(username)
                   .orElseThrow(() -> new RuntimeException("Korisnik nije nadjen"));
    }

    @PostMapping
    public Korisnik add(@RequestBody Korisnik k) {
        return repo.save(k);
    }
}