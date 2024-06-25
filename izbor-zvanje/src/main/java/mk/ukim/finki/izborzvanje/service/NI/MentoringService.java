package mk.ukim.finki.izborzvanje.service.NI;

import mk.ukim.finki.izborzvanje.model.Enumerations.StudyCycle;
import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
import mk.ukim.finki.izborzvanje.model.NICriteria.NICriteria;
import mk.ukim.finki.izborzvanje.model.Student;

import java.lang.classfile.Interfaces;
import java.util.List;

public interface MentoringService {
    List<Mentoring> findAll();
    Mentoring create(Student student, NICriteria NIcriteria, String title, Boolean isMentor, StudyCycle studyCycle);
    Mentoring findById(Long id);

}
