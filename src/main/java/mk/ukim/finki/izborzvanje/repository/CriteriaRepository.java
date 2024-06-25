package mk.ukim.finki.izborzvanje.repository;

import mk.ukim.finki.izborzvanje.model.Criteria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CriteriaRepository extends JpaRepository<Criteria,Long> {
}
