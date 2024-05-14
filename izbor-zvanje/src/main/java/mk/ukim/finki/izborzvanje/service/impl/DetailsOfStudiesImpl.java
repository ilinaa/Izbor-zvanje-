package mk.ukim.finki.izborzvanje.service.impl;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.DetailsOfStudies;
import mk.ukim.finki.izborzvanje.model.Enum.CycleOfStudies;
import mk.ukim.finki.izborzvanje.model.Enum.Semester;
import mk.ukim.finki.izborzvanje.model.Enum.TypeOfClass;
import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.model.exceptions.InvalidDetailsOfStudiesIdException;
import mk.ukim.finki.izborzvanje.repository.DetailsOfStudiesRepository;
import mk.ukim.finki.izborzvanje.service.DetailsOfStudiesService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetailsOfStudiesImpl implements DetailsOfStudiesService {
    private final DetailsOfStudiesRepository detailsOfStudiesRepository;

    public DetailsOfStudiesImpl(DetailsOfStudiesRepository detailsOfStudiesRepository) {
        this.detailsOfStudiesRepository = detailsOfStudiesRepository;
    }

    @Override
    public List<DetailsOfStudies> listAllCriteria() {
        return detailsOfStudiesRepository.findAll();
    }

    @Override
    public DetailsOfStudies findById(Long id) {
        return detailsOfStudiesRepository.findById(id).orElseThrow(InvalidDetailsOfStudiesIdException::new);
    }

    @Override
    public DetailsOfStudies create(Criteria criteria,
                                   String schoolYear,
                                   Semester semester,
                                   String subject,
                                   TypeOfClass typeOfClass,
                                   int numberOfClasses,
                                   int students,
                                   User user) {
        return detailsOfStudiesRepository.save(
                new DetailsOfStudies(criteria,
                schoolYear,
                semester,
                subject,
                typeOfClass,
                numberOfClasses,
                students,
                user));

    }
}
