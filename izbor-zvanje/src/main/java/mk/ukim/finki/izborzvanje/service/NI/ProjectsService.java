package mk.ukim.finki.izborzvanje.service.NI;

import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfWork;
import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
import mk.ukim.finki.izborzvanje.model.NICriteria.NICriteria;
import mk.ukim.finki.izborzvanje.model.NICriteria.Projects;

import java.util.List;

public interface ProjectsService {
    List<Projects> listAllProjects();
    public List<Projects> findByCriteriaId(Long criteriaId);
    Projects saveProject(Projects project);
    Projects createProject(String title, String fundedBy, NICriteria NIcriteria,
                           TypeOfWork typeOfWork, int yearStart, int yearEnd);
}
