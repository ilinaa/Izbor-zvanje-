package mk.ukim.finki.izborzvanje.service;

import mk.ukim.finki.izborzvanje.model.DiplomaThesis;
import mk.ukim.finki.izborzvanje.model.MasterThesis;

import java.util.List;

public interface DiplomaThesisService {
    List<DiplomaThesis> getDiplomaThesisByProfessorId(String username);
    public void getNOCriteriaFromDiplomaThesisByUser(String username);
}
