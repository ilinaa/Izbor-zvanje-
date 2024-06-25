package mk.ukim.finki.izborzvanje.service.NI;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfThesis;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfWork;
import mk.ukim.finki.izborzvanje.model.NICriteria.NICriteria;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;

import java.util.List;

public interface PublicationsService {
    List<Publications> listAllPublications();
    Publications findPublicationById(Long id);

    Publications savePublications(Publications publications);

    Publications createPublication(String authors, String title, int year, TypeOfThesis typeOfThesis, String locationName,
                                   String publicationMedium, NICriteria NIcriteria, TypeOfWork typeOfWork, int noOfAuthors);
}
