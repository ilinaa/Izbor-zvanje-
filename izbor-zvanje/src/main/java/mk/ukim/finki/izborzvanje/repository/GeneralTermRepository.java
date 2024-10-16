package mk.ukim.finki.izborzvanje.repository;

import mk.ukim.finki.izborzvanje.model.GeneralTerm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GeneralTermRepository extends JpaRepository<GeneralTerm,Long> {
}
