package mk.ukim.finki.izborzvanje.repository.NI;
import mk.ukim.finki.izborzvanje.model.NICriteria.Projects;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PublicationsRepository extends JpaRepository<Publications,Long> {
    List<Publications> findByNIcriteria_Id(Long id);
}
