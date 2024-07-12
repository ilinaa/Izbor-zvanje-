package mk.ukim.finki.izborzvanje.repository.NI;


import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
import mk.ukim.finki.izborzvanje.model.NICriteria.Projects;
import mk.ukim.finki.izborzvanje.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectsRepository extends JpaRepository<Projects,Long> {
    List<Projects> findByNIcriteriaAndUser(Criteria criteria, User user);
    List<Projects> findByNIcriteria(Criteria c);

}
