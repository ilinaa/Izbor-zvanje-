package mk.ukim.finki.izborzvanje.repository;

import mk.ukim.finki.izborzvanje.model.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface ReportRepository extends JpaRepository<Report, Long> {
}
