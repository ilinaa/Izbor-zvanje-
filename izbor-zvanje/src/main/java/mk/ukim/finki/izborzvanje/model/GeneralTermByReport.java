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

    boolean meetsCondition;

    public GeneralTermByReport(GeneralTerm term, Report report, String description,boolean meetsCondition) {
        this.term = term;
        this.report = report;
        this.description = description;
        this.meetsCondition = meetsCondition;
    }
}
