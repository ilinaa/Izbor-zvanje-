package mk.ukim.finki.izborzvanje.service;

import mk.ukim.finki.izborzvanje.model.Enumerations.TypeTerm;
import mk.ukim.finki.izborzvanje.model.GeneralTerm;
import org.bouncycastle.asn1.x509.GeneralName;

import java.util.List;

public interface GeneralTermService {
    public GeneralTerm create(Long id, String title, TypeTerm typeTerm);

    public List<GeneralTerm> findByTypeTermProfessor();
    public List<GeneralTerm> findByTypeTermAssociateProfessor();
}
