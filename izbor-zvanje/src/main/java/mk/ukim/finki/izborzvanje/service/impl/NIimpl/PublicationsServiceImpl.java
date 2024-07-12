//package mk.ukim.finki.izborzvanje.service.impl.NIimpl;
//import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfThesis;
//import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfWork;
//import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
//import mk.ukim.finki.izborzvanje.repository.NI.PublicationsRepository;
//import mk.ukim.finki.izborzvanje.service.NI.PublicationsService;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class PublicationsServiceImpl implements PublicationsService {
//
//    private final PublicationsRepository publicationsRepository;
//
//    public PublicationsServiceImpl(PublicationsRepository publicationsRepository) {
//        this.publicationsRepository = publicationsRepository;
//    }
//
//    @Override
//    public List<Publications> listAllPublications() {
//
//        return publicationsRepository.findAll();
//    }
//
//    @Override
//    public List<Publications> findByCriteriaId(Long criteriaId) {
//        return publicationsRepository.findByNIcriteria_Id(criteriaId);
//    }
//
//
//    @Override
//    public Publications createPublication(String authors, String title, int year, TypeOfThesis typeOfThesis, String locationName,
//                                          String publicationMedium, NICriteria NIcriteria, TypeOfWork typeOfWork, int noOfAuthors) {
//        return this.publicationsRepository.save(new Publications(
//                authors,
//                title,
//                year,
//                typeOfThesis,
//                locationName,
//                publicationMedium,
//                NIcriteria,
//                typeOfWork,
//                noOfAuthors
//        ));
//    }
//
//    @Override
//    public Publications create(String authors, String Title, int year, String locationName, int NoOfAuthors, NICriteria NIcriteria) {
//        return this.publicationsRepository.save(new Publications(
//                authors,
//                Title,
//                year,
//                locationName,
//                NoOfAuthors,
//                NIcriteria
//        ));
//    }
//
//
//    @Override
//    public Publications savePublications(Publications publications) {
//        return publicationsRepository.save(publications);
//    }
//
//    @Override
//    public Publications findById(Long id) {
//        return publicationsRepository.findById(id).orElseThrow(RuntimeException::new);
//    }
//
//    @Override
//    public Publications delete(Long id) {
//        Publications publications = publicationsRepository.findById(id).orElseThrow(RuntimeException::new);
//        this.publicationsRepository.delete(publications);
//        return publications;
//    }
//}