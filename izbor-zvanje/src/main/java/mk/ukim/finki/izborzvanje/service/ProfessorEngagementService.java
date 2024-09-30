package mk.ukim.finki.izborzvanje.service;

import mk.ukim.finki.izborzvanje.model.NOCriteria;
import mk.ukim.finki.izborzvanje.model.ProfessorEngagement;
import mk.ukim.finki.izborzvanje.model.User;

import java.util.List;

public interface ProfessorEngagementService {
    public List<ProfessorEngagement> getProfessorEngagementsByUsername(String username);
    public void getNOCriteriaFromProfessorEngagementByUser(String username);
}
