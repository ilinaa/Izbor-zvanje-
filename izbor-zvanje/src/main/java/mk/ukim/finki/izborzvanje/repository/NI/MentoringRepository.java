package mk.ukim.finki.izborzvanje.repository.NI;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
import mk.ukim.finki.izborzvanje.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface MentoringRepository extends JpaRepository<Mentoring,Long> {
    List<Mentoring> findByNIcriteriaAndUser(Criteria c, User user);
    List<Mentoring> findByNIcriteria(Criteria c);
}