package mk.ukim.finki.izborzvanje.service.NI;
import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.CriteriaDto;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfThesis;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfWork;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;

import java.util.List;

public interface PublicationsService {
    List<Publications> listAllPublications();

    public List<Publications> findByCriteriaId(Long criteriaId);

    Publications savePublications(Publications publications);

    Publications createPublication(String authors, String title, int year, TypeOfThesis typeOfThesis, String locationName,
                                   String publicationMedium, Criteria NIcriteria, TypeOfWork typeOfWork, int noOfAuthors);

    Publications create(String authors, String Title, int year, String locationName, int NoOfAuthors, Criteria NIcriteria);

    Publications findById(Long id);
    Publications delete(Long id);

    List<CriteriaDto> calculatePublishingPoints(String userId);

}