package mk.ukim.finki.izborzvanje.repository.NI;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PublicationsRepository extends JpaRepository<Publications,Long> {
}
