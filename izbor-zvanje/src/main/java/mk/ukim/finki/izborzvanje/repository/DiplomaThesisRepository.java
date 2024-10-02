package mk.ukim.finki.izborzvanje.repository;

import mk.ukim.finki.izborzvanje.model.DiplomaThesis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DiplomaThesisRepository extends JpaRepository<DiplomaThesis,Long> {
    List<DiplomaThesis> getDiplomaThesisByMentor_Id(String username);
}
