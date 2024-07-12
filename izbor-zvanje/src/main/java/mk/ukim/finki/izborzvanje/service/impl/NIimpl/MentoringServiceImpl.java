package mk.ukim.finki.izborzvanje.service.impl.NIimpl;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.CriteriaDto;
import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
import mk.ukim.finki.izborzvanje.model.Student;
import mk.ukim.finki.izborzvanje.repository.NI.MentoringRepository;
import mk.ukim.finki.izborzvanje.service.NI.MentoringService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class MentoringServiceImpl implements MentoringService {
    private  final MentoringRepository mentoringRepository;

    public MentoringServiceImpl(MentoringRepository mentoringRepository) {
        this.mentoringRepository = mentoringRepository;
    }

    @Override
    public List<Mentoring> findAll() {
        return mentoringRepository.findAll();
    }

    @Override
    public Mentoring create(Student student, Criteria NIcriteria, String title) {
        return null;
    }

    /*@Override
    public Mentoring create(Student student, NICriteria NIcriteria, String title) {
        return this.mentoringRepository.save(new Mentoring(student,NIcriteria,title));
    }*/

    @Override
    public Mentoring findById(Long id) {
        return mentoringRepository.findById(id).orElseThrow(RuntimeException::new);
    }

    @Override
    public List<Mentoring> findByCriteriaId(Long criteriaId) {
        return mentoringRepository.findByNIcriteria_Id(criteriaId);
    }
    @Override
    public void save(Mentoring mentoring) {
        mentoringRepository.save(mentoring);
    }

    @Override
    public Mentoring delete(Long id) {
       Mentoring mentoring = mentoringRepository.findById(id).orElseThrow(RuntimeException::new);
        this.mentoringRepository.delete(mentoring);
        return mentoring;
    }

    public List<CriteriaDto> calculateCriteriaPointsByUser(String userId) {
        List<CriteriaDto> dtos = new ArrayList<>();
        int i = 1;
        for (Object[] o : this.mentoringRepository.calculateCriteriaPointsByUser(userId)) {
            CriteriaDto spCriteriaDto = new CriteriaDto((String) o[0], (Double) o[1], false);
            i++;
            dtos.add(spCriteriaDto);
        }
        return dtos;
    }

}
