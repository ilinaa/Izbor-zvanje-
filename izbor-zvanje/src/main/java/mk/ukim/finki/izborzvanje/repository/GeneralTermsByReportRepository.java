package mk.ukim.finki.izborzvanje.repository;

import mk.ukim.finki.izborzvanje.model.GeneralTermByReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GeneralTermsByReportRepository extends JpaRepository<GeneralTermByReport,Long> {

}
