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
                    "FROM (SELECT no.user_id as cuser, c.name AS cname, c.points*15*no.number_of_classes*count(*) AS points\n" +
                    "      FROM nocriteria no JOIN criteria c ON no.criteria_id = c.id\n" +
                    "      WHERE c.id IN (1,2,3)"+
                    "      GROUP BY no.user_id, c.name, c.points, no.number_of_classes)\n" +
                    "WHERE cuser = :userId " +
                    "GROUP BY cname\n",
            nativeQuery = true)
    List<Object[]> calculateCycleOfStudiesPoints(@Param("userId") String userId);

    @Query(value = "SELECT c.name AS name, COUNT(*) * c.points AS points " +
            "FROM nocriteria no JOIN criteria c ON no.criteria_id = c.id" +
            "WHERE no.user_id = :userId AND " +
            "GROUP BY no.user_id, c.name, c.points",
            nativeQuery = true)
    List<Object[]> calculateBasicPoints(@Param("userId") String userId);
}
