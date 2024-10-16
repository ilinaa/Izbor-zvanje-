package mk.ukim.finki.izborzvanje.service;

import mk.ukim.finki.izborzvanje.model.Enumerations.TypeTerm;
import mk.ukim.finki.izborzvanje.model.GeneralTerm;

public interface GeneralTermService {
    public GeneralTerm create(Long id, String title, TypeTerm typeTerm);
}
