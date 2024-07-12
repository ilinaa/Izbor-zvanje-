package mk.ukim.finki.izborzvanje.repository.NI;

import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MentoringRepository extends JpaRepository<Mentoring,Long> {
    List<Mentoring> findByNIcriteria_Id(Long id);

    @Query(value = "SELECT c.name AS name, COUNT(*) * c.points AS points " +
            "FROM mentoring m " +
            "JOIN Criteria c ON m.nicriteria_id = c.id " +
            "WHERE m.user_id = :userId AND c.id BETWEEN 31 AND 39 " +
            "GROUP BY m.user_id, c.name, c.points",
            nativeQuery = true)
    List<Object[]> calculateCriteriaPointsByUser(@Param("userId") String userId);
}