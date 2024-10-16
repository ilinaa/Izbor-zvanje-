package mk.ukim.finki.izborzvanje.service.impl;

import mk.ukim.finki.izborzvanje.model.Enumerations.TypeTerm;
import mk.ukim.finki.izborzvanje.model.GeneralTerm;
import mk.ukim.finki.izborzvanje.repository.GeneralTermRepository;
import mk.ukim.finki.izborzvanje.service.GeneralTermService;
import org.springframework.stereotype.Service;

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
}
