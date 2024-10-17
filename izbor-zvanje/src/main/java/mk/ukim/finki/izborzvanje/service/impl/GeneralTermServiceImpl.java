package mk.ukim.finki.izborzvanje.service.impl;

import mk.ukim.finki.izborzvanje.model.Enumerations.TypeTerm;
import mk.ukim.finki.izborzvanje.model.GeneralTerm;
import mk.ukim.finki.izborzvanje.repository.GeneralTermRepository;
import mk.ukim.finki.izborzvanje.service.GeneralTermService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GeneralTermServiceImpl implements GeneralTermService {
    private final GeneralTermRepository generalTermRepository;

    public GeneralTermServiceImpl(GeneralTermRepository generalTermRepository) {
        this.generalTermRepository = generalTermRepository;
    }

    @Override
    public GeneralTerm create(Long id, String title, TypeTerm typeTerm) {
        GeneralTerm term = new GeneralTerm(id, title,typeTerm);
        return generalTermRepository.save(term);
    }

    @Override
    public List<GeneralTerm> findByTypeTermProfessor() {
        List<GeneralTerm> terms = generalTermRepository.findByTypeTerm(TypeTerm.GENERAL);
        terms.addAll(generalTermRepository.findByTypeTerm(TypeTerm.PROFESSOR));
        return terms;
    }

    @Override
    public List<GeneralTerm> findByTypeTermAssociateProfessor() {
        List<GeneralTerm> terms = generalTermRepository.findByTypeTerm(TypeTerm.GENERAL);
        terms.addAll(generalTermRepository.findByTypeTerm(TypeTerm.ASSOCIATE_PROFESSOR));
        return terms;
    }
}
