package mk.ukim.finki.izborzvanje.repository.NI;

import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MentoringRepository extends JpaRepository<Mentoring,Long> {
    List<Mentoring> findByNIcriteria_Id(Long id);


}