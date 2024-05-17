package mk.ukim.finki.izborzvanje.service;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.DetailsOfStudies;

import mk.ukim.finki.izborzvanje.model.Enumerations.Semester;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfClass;

import mk.ukim.finki.izborzvanje.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DetailsOfStudiesService {
    List<DetailsOfStudies> listAllCriteria();
    DetailsOfStudies findById(Long id);

    DetailsOfStudies create(Criteria cycleOfStudies, String schoolYear, Semester semester, String subject, TypeOfClass typeOfClass, int numberOfClasses, int students, User user);
}
