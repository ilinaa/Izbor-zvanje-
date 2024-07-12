package mk.ukim.finki.izborzvanje.service.impl;

import mk.ukim.finki.izborzvanje.model.*;

import mk.ukim.finki.izborzvanje.model.Enumerations.Semester;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfClass;

import mk.ukim.finki.izborzvanje.model.exceptions.InvalidDetailsOfStudiesIdException;
import mk.ukim.finki.izborzvanje.repository.NOCriteriaRepository;
import mk.ukim.finki.izborzvanje.service.NOCriteriaService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NOCriteriaServiceImpl implements NOCriteriaService {
    private final NOCriteriaRepository noCriteriaRepository;

    public NOCriteriaServiceImpl(NOCriteriaRepository noCriteriaRepository) {
        this.noCriteriaRepository = noCriteriaRepository;
    }

    @Override
    public List<NOCriteria> listAllCriteria() {
        return noCriteriaRepository.findAll();
    }

    @Override
    public NOCriteria findById(Long id) {
        return noCriteriaRepository.findById(id).orElseThrow(InvalidDetailsOfStudiesIdException::new);
    }

    @Override
    public NOCriteria create(Criteria criteria,
                             User user,
                             String schoolYear,
                             String subject,
                             String semester,
                             TypeOfClass typeOfClass,
                             int numberOfClasses,
                             int students) {
        return noCriteriaRepository.save(
                new NOCriteria(criteria,
                user,
                schoolYear,
                subject,
                semester,
                typeOfClass,
                numberOfClasses,
                students));
    }

    @Override
    public NOCriteria createMentorshipNOCriteria(Criteria criteria, User user, int studentsForMentorship) {
        return noCriteriaRepository.save(new NOCriteria(criteria,user,studentsForMentorship));
    }

    @Override
    public NOCriteria createWorkNOCriteria(Criteria criteria, User user, String titleOfWork) {
        return noCriteriaRepository.save(new NOCriteria(criteria,user,titleOfWork));
    }

    @Override
    public NOCriteria createTeachingNOCriteria(Criteria criteria, User user) {
        return noCriteriaRepository.save(new NOCriteria(criteria,user));
    }

    @Override
    public NOCriteria edit(Long criteriaId, String schoolYear, String subject, TypeOfClass typeOfClass, int numberOfClasses, int students) {
        NOCriteria criteria = this.findById(criteriaId);
        criteria.setSchoolYear(schoolYear);
        criteria.setSubject(subject);
        criteria.setTypeOfClass(typeOfClass);
        criteria.setNumberOfClasses(numberOfClasses);
        criteria.setStudents(students);

        return noCriteriaRepository.save(criteria);
    }

    @Override
    public List<NOCriteria> findByCriteriaIdAndUser(Long id, User user) {
        return noCriteriaRepository.findByCriteria_IdAndUser(id,user);
    }

    @Override
    public List<NOCriteriaDto> calculateCriteriaPointsByUser(String userId) {
        List<NOCriteriaDto> dtos = new ArrayList<>();
        int i = noCriteriaRepository.calculateCycleOfStudiesPoints(userId).size();
        for (Object[] o : this.noCriteriaRepository.calculateCycleOfStudiesPoints(userId)) {
            NOCriteriaDto dto = new NOCriteriaDto(i,(String) o[0], (Double) o[1]);
            i--;
            dtos.add(dto);
        }
        return dtos;
    }

    public List<NOCriteriaDto> calculateBasicPoints(String userId) {
        List<NOCriteriaDto> dtos = new ArrayList<>();
        int i = noCriteriaRepository.calculateBasicPoints(userId).size();
        for (Object[] o : this.noCriteriaRepository.calculateCycleOfStudiesPoints(userId)) {
            NOCriteriaDto dto = new NOCriteriaDto(i,(String) o[0], (Double) o[1]);
            i--;
            dtos.add(dto);
        }
        return dtos;
    }


}
