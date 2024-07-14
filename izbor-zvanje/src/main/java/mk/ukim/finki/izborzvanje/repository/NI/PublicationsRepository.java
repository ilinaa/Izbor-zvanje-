package mk.ukim.finki.izborzvanje.repository.NI;
import mk.ukim.finki.izborzvanje.model.CriteriaDto;
import mk.ukim.finki.izborzvanje.model.NICriteria.Projects;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PublicationsRepository extends JpaRepository<Publications,Long> {
    List<Publications> findByNIcriteria_Id(Long id);

    @Query( value = "SELECT name, SUM(points)/n" +
            " FROM (SELECT criteria.id as id, criteria.name as name," +
                    "criteria.points * publications.percentage_points as points" +
                    "FROM publications" +
                    "JOIN criteria ON criteria.id = publications.nicriteria_id" +
                    "WHERE publications.user_id = :userId " +
            ") " +
           " GROUP BY name;", nativeQuery = true
    )
    List<Object[]> calculatePublicationPoints(@Param("userId") String userId);
}
