package mk.ukim.finki.izborzvanje.service;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.NOCriteria;

import mk.ukim.finki.izborzvanje.model.Enumerations.Semester;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfClass;

import mk.ukim.finki.izborzvanje.model.NOCriteriaDto;
import mk.ukim.finki.izborzvanje.model.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;


public interface NOCriteriaService {
    List<NOCriteria> listAllCriteria();
    NOCriteria findById(Long id);

    NOCriteria create(Criteria criteria, User user, String schoolYear, String subject, String semester, TypeOfClass typeOfClass, int numberOfClasses, int students);
    NOCriteria createMentorshipNOCriteria(Criteria criteria, User user, int studentsForMentorship);
    NOCriteria createWorkNOCriteria(Criteria criteria, User user, String titleOfWork);
    NOCriteria createTeachingNOCriteria(Criteria criteria, User user);

    NOCriteria edit(Long criteriaId, String schoolYear, String subject, TypeOfClass typeOfClass, int numberOfClasses, int students);

    List<NOCriteria> findByCriteriaIdAndUser (Long id, User user);

    // Queries
    List<NOCriteriaDto> calculateCriteriaPointsByUser(String userId);
    List<NOCriteriaDto> calculateBasicPoints(String userId);
}
