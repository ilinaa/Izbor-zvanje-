package mk.ukim.finki.izborzvanje.repository;

import mk.ukim.finki.izborzvanje.model.MasterThesis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MasterThesisRepository extends JpaRepository<MasterThesis, Long> {
    List<MasterThesis> getMasterThesisByMentor_Id(String username);
}
