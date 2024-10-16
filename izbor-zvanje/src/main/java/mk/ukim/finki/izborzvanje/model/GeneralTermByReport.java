package mk.ukim.finki.izborzvanje.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class GeneralTermByReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne
    GeneralTerm term;

    @ManyToOne
    Report report;

    String description;

    public GeneralTermByReport(GeneralTerm term, Report report, String description) {
        this.term = term;
        this.report = report;
        this.description = description;
    }
}
