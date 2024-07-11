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
    public NOCriteria delete(Long criteriaId) {
        NOCriteria criteria = this.findById(criteriaId);
        noCriteriaRepository.delete(criteria);
        return criteria;
    }

    @Override
    public List<NOCriteria> findByCriteriaIdAndUser(Long id, User user) {
        return noCriteriaRepository.findByCriteria_IdAndUser(id,user);
    }

    @Override
    public List<NOCriteriaDto> calculateCriteriaPointsByUser(String userId) {
        List<NOCriteriaDto> dtos = new ArrayList<>();

        List<Object[]> cycleOfStudiesPoints = noCriteriaRepository.calculateCycleOfStudiesPoints(userId);
        for (int i = 0; i < cycleOfStudiesPoints.size(); i++) {
            Object[] o = cycleOfStudiesPoints.get(i);
            Double points = (Double) o[1];
            String formattedPoints = String.format("%.2f", points);
            NOCriteriaDto dto = new NOCriteriaDto(i + 1, (String) o[0], Double.parseDouble(formattedPoints));  // Adjust index starting from 1
            dtos.add(dto);
        }

        List<Object[]> teachingPoints = noCriteriaRepository.calculateTeachingPoints(userId);
        for (int j = 0; j < teachingPoints.size(); j++) {
            Object[] o = teachingPoints.get(j);
            Double points = (Double) o[1];
            String formattedPoints = String.format("%.2f", points);
            NOCriteriaDto dto = new NOCriteriaDto(cycleOfStudiesPoints.size() + j + 1, (String) o[0], Double.parseDouble(formattedPoints));  // Adjust index starting from the next available number
            dtos.add(dto);
        }

        List<Object[]> mentoringPoints = noCriteriaRepository.calculateMentoringPoints(userId);
        for (int k = 0; k < mentoringPoints.size(); k++) {
            Object[] o = mentoringPoints.get(k);
            Double points = (Double) o[1];
            String formattedPoints = String.format("%.2f", points);
            NOCriteriaDto dto = new NOCriteriaDto(cycleOfStudiesPoints.size() + teachingPoints.size() + k + 1, (String) o[0], Double.parseDouble(formattedPoints));  // Adjust index starting from the next available number
            dtos.add(dto);
        }

        return dtos;
    }

}
