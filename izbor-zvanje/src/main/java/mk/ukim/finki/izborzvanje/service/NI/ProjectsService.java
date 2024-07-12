package mk.ukim.finki.izborzvanje.service.NI;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.NICriteria.Projects;

import java.util.List;

public interface ProjectsService {
    List<Projects> listAllProjects();
     List<Projects> findByCriteriaId(Long criteriaId);
    Projects saveProject(Projects project);
    Projects createProject(String title, String fundedBy, Criteria NIcriteria,
                           int yearStart, int yearEnd);
    Projects findById(Long id);
    Projects delete(Long id);
}
