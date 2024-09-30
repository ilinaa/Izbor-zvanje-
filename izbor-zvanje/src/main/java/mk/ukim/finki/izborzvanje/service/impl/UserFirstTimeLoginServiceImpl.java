package mk.ukim.finki.izborzvanje.service.impl;

import mk.ukim.finki.izborzvanje.model.UserFirstTimeLogin;
import mk.ukim.finki.izborzvanje.repository.UserFirstTimeLoginRepository;
import mk.ukim.finki.izborzvanje.service.MasterThesisService;
import mk.ukim.finki.izborzvanje.service.ProfessorEngagementService;
import mk.ukim.finki.izborzvanje.service.UserFirstTimeLoginService;
import org.springframework.stereotype.Service;

@Service
public class UserFirstTimeLoginServiceImpl implements UserFirstTimeLoginService {
    private final UserFirstTimeLoginRepository userFirstTimeLoginRepository;
    private final ProfessorEngagementService professorEngagementService;
    private final MasterThesisService masterThesisService;

    public UserFirstTimeLoginServiceImpl(UserFirstTimeLoginRepository userFirstTimeLoginRepository, ProfessorEngagementService professorEngagementService, MasterThesisService masterThesisService) {
        this.userFirstTimeLoginRepository = userFirstTimeLoginRepository;
        this.professorEngagementService = professorEngagementService;
        this.masterThesisService = masterThesisService;
    }

    @Override
    public void checkIfUserExistsInList(String username) {
        if (userFirstTimeLoginRepository.getUserFirstTimeLoginByUsername(username) == null) {
            professorEngagementService.getNOCriteriaFromProfessorEngagementByUser(username);
            masterThesisService.getMentoringFromMasterThesisByUser(username);
            addUser(username);
        }
    }

    @Override
    public void addUser(String username) {
        userFirstTimeLoginRepository.save(new UserFirstTimeLogin(username, false));
    }
}
