package mk.ukim.finki.izborzvanje.service;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.NOCriteria;

import mk.ukim.finki.izborzvanje.model.Enumerations.Semester;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfClass;

import mk.ukim.finki.izborzvanje.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface NOCriteriaService {
    List<NOCriteria> listAllCriteria();
    NOCriteria findById(Long id);

    NOCriteria create(Criteria cycleOfStudies, String schoolYear, Semester semester, String subject, TypeOfClass typeOfClass, int numberOfClasses, int students, User user);

    NOCriteria findByCriteriaIdAndUser (Long id, User user);
}
