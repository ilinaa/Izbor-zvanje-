package mk.ukim.finki.izborzvanje.repository.NI;


import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
import mk.ukim.finki.izborzvanje.model.NICriteria.Projects;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectsRepository extends JpaRepository<Projects,Long> {
    List<Projects> findByNIcriteria_Id(Long id);

}
