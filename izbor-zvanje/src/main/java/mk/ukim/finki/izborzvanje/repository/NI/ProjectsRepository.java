package mk.ukim.finki.izborzvanje.repository.NI;


import mk.ukim.finki.izborzvanje.model.NICriteria.Projects;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectsRepository extends JpaRepository<Projects,Long> {

}
