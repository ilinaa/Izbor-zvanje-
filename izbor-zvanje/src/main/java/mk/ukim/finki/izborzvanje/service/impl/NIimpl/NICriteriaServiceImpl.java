package mk.ukim.finki.izborzvanje.service.impl.NIimpl;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.NICriteria.NICriteria;
import mk.ukim.finki.izborzvanje.model.Subject;
import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.model.exceptions.SubjectNotFoundException;
import mk.ukim.finki.izborzvanje.repository.NI.NiCriteriaRepository;
import mk.ukim.finki.izborzvanje.service.NI.NICriteriaService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class NICriteriaServiceImpl implements NICriteriaService {
    private final NiCriteriaRepository niCriteriaRepository;

    public NICriteriaServiceImpl(NiCriteriaRepository niCriteriaRepository) {
        this.niCriteriaRepository = niCriteriaRepository;
    }


    @Override
    public List<NICriteria> ListAllCriteria() {
        return niCriteriaRepository.findAll();
    }

    @Override
    public NICriteria findById(Long id) {
        return niCriteriaRepository.findById(id).orElseThrow(RuntimeException::new);
    }

    @Override
    public NICriteria create(Criteria criteria, User user, String name, int points) {
        return niCriteriaRepository.save(new NICriteria(criteria,user,name,points));
    }

    @Override
    public List<NICriteria> findByCriteriaIdAndUser(Long id, User user) {
        return this.niCriteriaRepository.findByIdAndUser(id, user);
    }

    @Override
    public NICriteria findByCriteriaAndUser(Long id, User user) {
        return this.niCriteriaRepository.findByCriteria_IdAndUser(id,user);
    }


}
