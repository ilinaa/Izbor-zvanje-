package mk.ukim.finki.izborzvanje.service;

import mk.ukim.finki.izborzvanje.model.MasterThesis;

import java.util.List;

public interface MasterThesisService {
    List<MasterThesis> getMasterThesisByProfessorId(String username);
    public void getMentoringFromMasterThesisByUser(String username);
}
