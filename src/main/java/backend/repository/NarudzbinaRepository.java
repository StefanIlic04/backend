package backend.repository;

import backend.model.Narudzbina;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NarudzbinaRepository extends JpaRepository<Narudzbina, Long> {
}