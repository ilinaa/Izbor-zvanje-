package mk.ukim.finki.izborzvanje.repository.NI;

import mk.ukim.finki.izborzvanje.model.NICriteria.NICriteria;
import mk.ukim.finki.izborzvanje.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NiCriteriaRepository extends JpaRepository<NICriteria, Long> {
     List<NICriteria> findByIdAndUser(Long id, User user);
     NICriteria findByCriteria_IdAndUser(Long id, User user);
}
