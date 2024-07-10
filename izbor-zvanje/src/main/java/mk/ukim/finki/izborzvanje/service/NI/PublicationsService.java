package mk.ukim.finki.izborzvanje.service.NI;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfThesis;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfWork;
import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
import mk.ukim.finki.izborzvanje.model.NICriteria.NICriteria;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;

import java.util.List;

public interface PublicationsService {
    List<Publications> listAllPublications();

    public List<Publications> findByCriteriaId(Long criteriaId);

    Publications savePublications(Publications publications);

    Publications createPublication(String authors, String title, int year, TypeOfThesis typeOfThesis, String locationName,
                                   String publicationMedium, NICriteria NIcriteria, TypeOfWork typeOfWork, int noOfAuthors);

    Publications create(String authors, String Title, int year, String locationName, int NoOfAuthors, NICriteria NIcriteria);

    Publications findById(Long id);


}