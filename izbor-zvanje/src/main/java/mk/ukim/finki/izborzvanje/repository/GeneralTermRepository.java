package mk.ukim.finki.izborzvanje.repository;

import mk.ukim.finki.izborzvanje.model.Enumerations.TypeTerm;
import mk.ukim.finki.izborzvanje.model.GeneralTerm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GeneralTermRepository extends JpaRepository<GeneralTerm,Long> {
    List<GeneralTerm> findByTypeTerm(TypeTerm typeTerm);
}
