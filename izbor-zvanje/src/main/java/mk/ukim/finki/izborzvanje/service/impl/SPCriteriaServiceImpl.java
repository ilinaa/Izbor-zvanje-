package mk.ukim.finki.izborzvanje.service.impl;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.NOCriteria;
import mk.ukim.finki.izborzvanje.model.SPCriteria;
import mk.ukim.finki.izborzvanje.model.exceptions.SPCriteriaNotFoundException;
import mk.ukim.finki.izborzvanje.repository.SPCriteriaRepository;
import mk.ukim.finki.izborzvanje.service.SPCriteriaService;
import mk.ukim.finki.izborzvanje.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SPCriteriaServiceImpl implements SPCriteriaService {

    private final SPCriteriaRepository spCriteriaRepository;

    public SPCriteriaServiceImpl(SPCriteriaRepository spCriteriaRepository) {
        this.spCriteriaRepository = spCriteriaRepository;
    }

    @Override
    public List<SPCriteria> listAllSPCriteria() {
        return this.spCriteriaRepository.findAll();
    }

    @Override
    public SPCriteria findById(Long id) {
        return this.spCriteriaRepository.findById(id).orElseThrow(SPCriteriaNotFoundException::new);
    }

    @Override
    public SPCriteria create(Criteria criteria, User user, String name, int points) {
        return this.spCriteriaRepository.save(new SPCriteria(criteria,user,name,points));
    }

    @Override
    public SPCriteria findByCriteriaIdAndUser(Long id, User user) {
        return this.spCriteriaRepository.findByIdAndUser(id,user);
    }
}
