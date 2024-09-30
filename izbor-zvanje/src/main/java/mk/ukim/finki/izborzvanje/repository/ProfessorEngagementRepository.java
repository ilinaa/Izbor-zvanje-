package mk.ukim.finki.izborzvanje.repository;

import mk.ukim.finki.izborzvanje.model.ProfessorEngagement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProfessorEngagementRepository extends JpaRepository<ProfessorEngagement, String> {
    List<ProfessorEngagement> getProfessorEngagementByProfessorId(String username);
}
