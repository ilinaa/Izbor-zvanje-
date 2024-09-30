package mk.ukim.finki.izborzvanje.service.impl;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.Enumerations.StudyCycle;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfClass;
import mk.ukim.finki.izborzvanje.model.ProfessorEngagement;
import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.repository.ProfessorEngagementRepository;
import mk.ukim.finki.izborzvanje.service.CriteriaService;
import mk.ukim.finki.izborzvanje.service.NOCriteriaService;
import mk.ukim.finki.izborzvanje.service.ProfessorEngagementService;
import mk.ukim.finki.izborzvanje.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessorEngagementServiceImpl implements ProfessorEngagementService {
    private final ProfessorEngagementRepository professorEngagementRepository;

    private final CriteriaService criteriaService;
    private final NOCriteriaService noCriteriaService;
    private final UserService userService;

    public ProfessorEngagementServiceImpl(ProfessorEngagementRepository professorEngagementRepository, CriteriaService criteriaService, NOCriteriaService noCriteriaService, UserService userService) {
        this.professorEngagementRepository = professorEngagementRepository;
        this.criteriaService = criteriaService;
        this.noCriteriaService = noCriteriaService;
        this.userService = userService;
    }

    public Criteria getCriteriaFromCycle(StudyCycle cycle){
        return switch (cycle) {
            case UNDERGRADUATE -> criteriaService.findById(1L);
            case MASTER -> criteriaService.findById(2L);
            case PHD -> criteriaService.findById(3L);
            default -> throw new IllegalArgumentException("Unknown study cycle");
        };
    }

    @Override
    public List<ProfessorEngagement> getProfessorEngagementsByUsername(String username) {
        return professorEngagementRepository.getProfessorEngagementByProfessorId(username);
    }

    @Override
    public void getNOCriteriaFromProfessorEngagementByUser(String username) {
        List<ProfessorEngagement> engagements = getProfessorEngagementsByUsername(username);
        if(!engagements.isEmpty()){
        for(ProfessorEngagement engagement: engagements){
//                   criteria,
//                   user,
//                   schoolYear,
//                   subject,
//                   semester,
//                   typeOfClass,
//                   numberOfClasses,
//                   students)
            User user = userService.findById(username);
            StudyCycle cycle = engagement.getSubject().getCycle();
            Criteria criteria = getCriteriaFromCycle(cycle);
            String schoolYear = engagement.getSemester().getYear();
            String subject = engagement.getSubject().getName();
            String semester = engagement.getSemester().getSemesterType().name();
            TypeOfClass typeOfClass = engagement.getClassType();
            int numberOfClasses = engagement.getNumberOfClasses().intValue();
            int students = engagement.getNumberOfStudents();
            noCriteriaService.create(criteria,user,schoolYear,subject,semester,typeOfClass,numberOfClasses,students);
        }}

    }
}

