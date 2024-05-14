package mk.ukim.finki.izborzvanje.service.impl;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.NOCriteria;
import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.model.exceptions.InvalidNOCriteriaIdException;
import mk.ukim.finki.izborzvanje.repository.NOCriteriaRepository;
import mk.ukim.finki.izborzvanje.service.NOCriteriaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NOCriteriaServiceImpl implements NOCriteriaService {

    private final NOCriteriaRepository noCriteriaRepository;

    public NOCriteriaServiceImpl(NOCriteriaRepository noCriteriaRepository) {
        this.noCriteriaRepository = noCriteriaRepository;
    }

    @Override
    public List<NOCriteria> listAllNoCriteria() {
        return noCriteriaRepository.findAll();
    }

    @Override
    public NOCriteria findById(Long id) {
        return noCriteriaRepository.findById(id).orElseThrow(InvalidNOCriteriaIdException::new);
    }



    @Override
    public NOCriteria create(Criteria criteria, User user) {
        return noCriteriaRepository.save(new NOCriteria(criteria, user));
    }

    @Override
    public NOCriteria findByCriteriaIdAndUser(Long id, User user) {
        return noCriteriaRepository.findByCriteria_IdAndUser(id,user);
    }
}
