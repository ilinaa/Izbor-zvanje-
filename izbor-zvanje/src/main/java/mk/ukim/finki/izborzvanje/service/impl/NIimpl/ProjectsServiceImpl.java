//package mk.ukim.finki.izborzvanje.service.impl.NIimpl;
//
//import mk.ukim.finki.izborzvanje.model.NICriteria.Projects;
//import mk.ukim.finki.izborzvanje.repository.NI.ProjectsRepository;
//import mk.ukim.finki.izborzvanje.service.NI.ProjectsService;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class ProjectsServiceImpl implements ProjectsService {
//
//
//    private final ProjectsRepository projectsRepository;
//
//    public ProjectsServiceImpl(ProjectsRepository projectsRepository) {
//        this.projectsRepository = projectsRepository;
//    }
//
//    @Override
//    public List<Projects> listAllProjects() {
//
//        return projectsRepository.findAll();
//    }
//
//    @Override
//    public List<Projects> findByCriteriaId(Long criteriaId) {
//        return projectsRepository.findByNIcriteria_Id(criteriaId);
//    }
//
//
//    @Override
//    public Projects createProject(String title, String fundedBy, NICriteria NIcriteria,
//                                  int yearStart, int yearEnd) {
//        return this.projectsRepository.save(new Projects(
//                title,
//                fundedBy,
//                NIcriteria,
//                yearStart,
//                yearEnd
//        ));
//    }
//
//    @Override
//    public Projects findById(Long id) {
//        return projectsRepository.findById(id).orElseThrow(RuntimeException:: new);
//    }
//
//    @Override
//    public Projects delete(Long id) {
//        Projects projects = projectsRepository.findById(id).orElseThrow(RuntimeException::new);
//        this.projectsRepository.delete(projects);
//        return projects;
//    }
//
//
//    @Override
//    public Projects saveProject(Projects project) {
//        return projectsRepository.save(project);
//    }
//}
//
