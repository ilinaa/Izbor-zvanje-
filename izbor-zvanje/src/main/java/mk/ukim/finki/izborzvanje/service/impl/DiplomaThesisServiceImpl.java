package mk.ukim.finki.izborzvanje.service.impl;

import mk.ukim.finki.izborzvanje.model.DiplomaThesis;
import mk.ukim.finki.izborzvanje.model.NOCriteria;
import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.repository.DiplomaThesisRepository;
import mk.ukim.finki.izborzvanje.service.CriteriaService;
import mk.ukim.finki.izborzvanje.service.DiplomaThesisService;
import mk.ukim.finki.izborzvanje.service.NOCriteriaService;
import mk.ukim.finki.izborzvanje.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiplomaThesisServiceImpl implements DiplomaThesisService {
    private final DiplomaThesisRepository diplomaThesisRepository;
    private final UserService userService;
    private final NOCriteriaService noCriteriaService;
    private final CriteriaService criteriaService;

    public DiplomaThesisServiceImpl(DiplomaThesisRepository diplomaThesisRepository, UserService userService, NOCriteriaService noCriteriaService, CriteriaService criteriaService) {
        this.diplomaThesisRepository = diplomaThesisRepository;
        this.userService = userService;
        this.noCriteriaService = noCriteriaService;
        this.criteriaService = criteriaService;
    }

    @Override
    public List<DiplomaThesis> getDiplomaThesisByProfessorId(String username) {
        return diplomaThesisRepository.getDiplomaThesisByMentor_Id(username);
    }

    @Override
    public void getNOCriteriaFromDiplomaThesisByUser(String username) {
        List<DiplomaThesis> diplomaThesisList = getDiplomaThesisByProfessorId(username);
        User user = userService.findById(username);
        for(DiplomaThesis thesis: diplomaThesisList){
                noCriteriaService.createMentorshipNOCriteria(criteriaService.findById(10L),user,1);

            if (thesis.getFirstMember()!= null){
                noCriteriaService.createMentorshipNOCriteria(criteriaService.findById(15L), userService.findById(thesis.getFirstMember().getId()), 1);
            }
            if (thesis.getSecondMember()!= null){
               noCriteriaService.createMentorshipNOCriteria(criteriaService.findById(15L), userService.findById(thesis.getSecondMember().getId()),1);
            }

        }
    }
}
