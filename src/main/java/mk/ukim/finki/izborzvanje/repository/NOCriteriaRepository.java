package mk.ukim.finki.izborzvanje.repository;

import mk.ukim.finki.izborzvanje.model.NOCriteria;
import mk.ukim.finki.izborzvanje.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface NOCriteriaRepository extends JpaRepository<NOCriteria, Long> {

//    @Query("SELECT SUM(nc.criteria.points * 15 * ds.numberOfClasses) " +
//            "FROM NOCriteria nc JOIN DetailsOfStudies ds ON nc.criteria.Id = ds.criteria.Id AND nc.user.username=ds.user.username " +
//            "group by nc.user, nc.criteria.Id")
//    Double calculatePointsByNcId();

    NOCriteria findByCriteria_IdAndUser(Long id, User user);


}


