package mk.ukim.finki.izborzvanje.service.NI;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.CriteriaDto;
import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
import mk.ukim.finki.izborzvanje.model.Student;


import java.util.ArrayList;
import java.util.List;

public interface MentoringService {
    List<Mentoring> findAll();
    Mentoring create(Student student, Criteria NIcriteria, String title);
    Mentoring findById(Long id);

    List<Mentoring> findByCriteriaId(Long criteriaId);


    void save(Mentoring mentoring);
    Mentoring delete(Long id);
    List<CriteriaDto> calculateCriteriaPointsByUser(String userId);
}

