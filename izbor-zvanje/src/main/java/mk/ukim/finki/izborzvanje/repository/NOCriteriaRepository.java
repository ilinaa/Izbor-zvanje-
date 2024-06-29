package mk.ukim.finki.izborzvanje.repository;

import mk.ukim.finki.izborzvanje.model.NOCriteria;
import mk.ukim.finki.izborzvanje.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NOCriteriaRepository extends JpaRepository<NOCriteria, Long> {
    List<NOCriteria> findByCriteria_IdAndUser(Long id, User user);
}
