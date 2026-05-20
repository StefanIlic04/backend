package backend.controller;

import backend.model.Proizvod;
import backend.repository.ProizvodRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/proizvodi")
public class ProizvodController {

    private final ProizvodRepository proizvodRepository;

    public ProizvodController(ProizvodRepository proizvodRepository) {
        this.proizvodRepository = proizvodRepository;
    }

    @GetMapping
    public List<Proizvod> getAllProizvodi() {
        return proizvodRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Proizvod> getProizvodById(@PathVariable Long id) {
        return proizvodRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Proizvod createProizvod(@RequestBody Proizvod proizvod) {
        return proizvodRepository.save(proizvod);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Proizvod> updateProizvod(@PathVariable Long id, @RequestBody Proizvod izmenjenProizvod) {
        return proizvodRepository.findById(id)
                .map(proizvod -> {
                    proizvod.setNaziv(izmenjenProizvod.getNaziv());
                    proizvod.setCena(izmenjenProizvod.getCena());
                    proizvod.setSlikaUrl(izmenjenProizvod.getSlikaUrl());
                    proizvod.setKategorija(izmenjenProizvod.getKategorija());
                    return ResponseEntity.ok(proizvodRepository.save(proizvod));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProizvod(@PathVariable Long id) {
        if (proizvodRepository.existsById(id)) {
            proizvodRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}