package mk.ukim.finki.izborzvanje.service.impl.NIimpl;

import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfWork;
import mk.ukim.finki.izborzvanje.model.NICriteria.NICriteria;
import mk.ukim.finki.izborzvanje.model.NICriteria.Projects;
import mk.ukim.finki.izborzvanje.repository.NI.ProjectsRepository;
import mk.ukim.finki.izborzvanje.model.exceptions.InvalidProjectIdException;
import mk.ukim.finki.izborzvanje.service.NI.ProjectsService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectsServiceImpl implements ProjectsService {

    private final ProjectsRepository projectsRepository;

    public ProjectsServiceImpl(ProjectsRepository projectsRepository) {
        this.projectsRepository = projectsRepository;
    }

    @Override
    public List<Projects> listAllProjects() {

        return projectsRepository.findAll();
    }

    @Override
    public Projects findProjectById(Long id) {

        return projectsRepository.findById(id).orElseThrow(() ->
                new InvalidProjectIdException("Project with id " + id + " doesn't exist"));
    }

    @Override
    public Projects createProject(String title, String fundedBy, NICriteria NIcriteria,
                                  TypeOfWork typeOfWork, int yearStart, int yearEnd) {
        return this.projectsRepository.save(new Projects(
                title,
                fundedBy,
                NIcriteria,
                typeOfWork,
                yearStart,
                yearEnd
        ));
    }


    @Override
    public Projects saveProject(Projects project) {
        return projectsRepository.save(project);
    }
}

