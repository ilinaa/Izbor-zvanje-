package mk.ukim.finki.izborzvanje.service.NI;

import mk.ukim.finki.izborzvanje.model.Enumerations.StudyCycle;
import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
import mk.ukim.finki.izborzvanje.model.NICriteria.NICriteria;
import mk.ukim.finki.izborzvanje.model.Student;


import java.util.List;

public interface MentoringService {
    List<Mentoring> findAll();
    Mentoring create(Student student, NICriteria NIcriteria, String title);
    Mentoring findById(Long id);

    List<Mentoring> findByCriteriaId(Long criteriaId);


    void save(Mentoring mentoring);
}

