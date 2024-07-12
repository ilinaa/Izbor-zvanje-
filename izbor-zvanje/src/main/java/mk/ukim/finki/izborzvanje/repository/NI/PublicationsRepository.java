package mk.ukim.finki.izborzvanje.repository.NI;
import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
import mk.ukim.finki.izborzvanje.model.NICriteria.Projects;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.repository.CriteriaRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PublicationsRepository extends JpaRepository<Publications,Long> {
    List<Publications> findByNIcriteriaAndUser(Criteria criteria, User user);
    List<Publications> findByNIcriteria(Criteria c);
}
