package mk.ukim.finki.izborzvanje.repository;

import mk.ukim.finki.izborzvanje.model.NOCriteria;
import mk.ukim.finki.izborzvanje.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface NOCriteriaRepository extends JpaRepository<NOCriteria, Long> {
    List<NOCriteria> findByCriteria_IdAndUser(Long id, User user);

    @Query(value =
            "SELECT cname , SUM(points)\n" +
            "FROM view2\n" +
            "WHERE cuser = :userId " +
            "group by cname",
            nativeQuery = true)
    List<Object[]> calculateCycleOfStudiesPoints(@Param("userId") String userId);
}
