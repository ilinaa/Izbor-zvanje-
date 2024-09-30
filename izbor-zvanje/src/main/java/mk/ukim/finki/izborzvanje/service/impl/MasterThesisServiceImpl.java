package mk.ukim.finki.izborzvanje.service.impl;

import mk.ukim.finki.izborzvanje.model.*;
import mk.ukim.finki.izborzvanje.repository.MasterThesisRepository;
import mk.ukim.finki.izborzvanje.service.CriteriaService;
import mk.ukim.finki.izborzvanje.service.MasterThesisService;
import mk.ukim.finki.izborzvanje.service.NI.MentoringService;
import mk.ukim.finki.izborzvanje.service.NOCriteriaService;
import mk.ukim.finki.izborzvanje.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MasterThesisServiceImpl implements MasterThesisService {
    private final MasterThesisRepository masterThesisRepository;
    private final CriteriaService criteriaService;
    private final UserService userService;
    private final MentoringService mentoringService;
    private final NOCriteriaService noCriteriaService;


    public MasterThesisServiceImpl(MasterThesisRepository masterThesisRepository, CriteriaService criteriaService, UserService userService, MentoringService mentoringService, NOCriteriaService noCriteriaService) {
        this.masterThesisRepository = masterThesisRepository;
        this.criteriaService = criteriaService;
        this.userService = userService;
        this.mentoringService = mentoringService;
        this.noCriteriaService = noCriteriaService;
    }

    @Override
    public List<MasterThesis> getMasterThesisByProfessorId(String username) {
        return  masterThesisRepository.getMasterThesisByMentor_Id(username);
    }

    @Override
    public void getMentoringFromMasterThesisByUser(String username) {
      // Student student, Criteria NIcriteria, String title, User user
        List<MasterThesis> masterThesisList = getMasterThesisByProfessorId(username);
        for(MasterThesis thesis: masterThesisList){
            Student student = thesis.getStudent();
            Criteria criteria = criteriaService.findById(33L);
            String title = thesis.getTitle();
            User user = userService.findById(username);

            mentoringService.create(student,criteria,title,user);

            if (thesis.getFirstMember()!= null){
                NOCriteria noCriteria = noCriteriaService.findByCriteriaIdAndUser(13L, userService.findById(thesis.getFirstMember().getId())).get(0);
                noCriteriaService.edit(noCriteria.getId(),noCriteria.getStudentsForMentorship()+1);
            }
            if (thesis.getSecondMember()!= null){
                NOCriteria noCriteria = noCriteriaService.findByCriteriaIdAndUser(13L, userService.findById(thesis.getSecondMember().getId())).get(0);
                noCriteriaService.edit(noCriteria.getId(),noCriteria.getStudentsForMentorship()+1);
            }
        }
    }
}
