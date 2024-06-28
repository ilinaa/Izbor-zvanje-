package mk.ukim.finki.izborzvanje.repository;

import mk.ukim.finki.izborzvanje.model.SPCriteria;
import mk.ukim.finki.izborzvanje.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SPCriteriaRepository extends JpaRepository<SPCriteria, Long> {
    public List<SPCriteria> findByCriteriaIdAndUser(Long id, User user);

}
