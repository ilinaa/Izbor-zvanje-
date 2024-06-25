package mk.ukim.finki.izborzvanje.repository;

import mk.ukim.finki.izborzvanje.model.SPCriteria;
import mk.ukim.finki.izborzvanje.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SPCriteriaRepository extends JpaRepository<SPCriteria, Long> {

    public SPCriteria findByIdAndUser(Long id, User user);
}
