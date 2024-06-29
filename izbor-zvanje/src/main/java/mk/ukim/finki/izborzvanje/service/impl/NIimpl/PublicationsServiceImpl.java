package mk.ukim.finki.izborzvanje.service.impl.NIimpl;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfThesis;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfWork;
import mk.ukim.finki.izborzvanje.model.NICriteria.NICriteria;
import mk.ukim.finki.izborzvanje.model.NICriteria.Projects;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
import mk.ukim.finki.izborzvanje.model.exceptions.InvalidPublicationIdException;
import mk.ukim.finki.izborzvanje.repository.NI.PublicationsRepository;
import mk.ukim.finki.izborzvanje.service.NI.PublicationsService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PublicationsServiceImpl implements PublicationsService {

    private final PublicationsRepository publicationsRepository;

    public PublicationsServiceImpl(PublicationsRepository publicationsRepository) {
        this.publicationsRepository = publicationsRepository;
    }

    @Override
    public List<Publications> listAllPublications() {

        return publicationsRepository.findAll();
    }

    @Override
    public Publications findPublicationById(Long id) {
        return publicationsRepository.findById(id).orElseThrow(InvalidPublicationIdException::new);
    }

    @Override
    public Publications createPublication(String authors, String title, int year, TypeOfThesis typeOfThesis, String locationName,
                                          String publicationMedium, NICriteria NIcriteria, TypeOfWork typeOfWork, int noOfAuthors) {
        return this.publicationsRepository.save(new Publications(
                authors,
                title,
                year,
                typeOfThesis,
                locationName,
                publicationMedium,
                NIcriteria,
                typeOfWork,
                noOfAuthors
        ));
    }

    @Override
    public Publications savePublications(Publications publications) {
        return publicationsRepository.save(publications);
    }
}
