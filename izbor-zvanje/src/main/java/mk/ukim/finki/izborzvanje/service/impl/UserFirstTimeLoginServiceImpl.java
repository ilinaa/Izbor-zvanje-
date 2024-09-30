package mk.ukim.finki.izborzvanje.service.impl;

import mk.ukim.finki.izborzvanje.model.UserFirstTimeLogin;
import mk.ukim.finki.izborzvanje.repository.UserFirstTimeLoginRepository;
import mk.ukim.finki.izborzvanje.service.ProfessorEngagementService;
import mk.ukim.finki.izborzvanje.service.UserFirstTimeLoginService;
import org.springframework.stereotype.Service;

@Service
public class UserFirstTimeLoginServiceImpl implements UserFirstTimeLoginService {
    private final UserFirstTimeLoginRepository userFirstTimeLoginRepository;
    private final ProfessorEngagementService professorEngagementService;

    public UserFirstTimeLoginServiceImpl(UserFirstTimeLoginRepository userFirstTimeLoginRepository, ProfessorEngagementService professorEngagementService) {
        this.userFirstTimeLoginRepository = userFirstTimeLoginRepository;
        this.professorEngagementService = professorEngagementService;
    }

    @Override
    public void checkIfUserExistsInList(String username) {
        if (userFirstTimeLoginRepository.getUserFirstTimeLoginByUsername(username) == null) {
            professorEngagementService.getNOCriteriaFromProfessorEngagementByUser(username);

            addUser(username);
        }
    }

    @Override
    public void addUser(String username) {
        userFirstTimeLoginRepository.save(new UserFirstTimeLogin(username, false));
    }
}
