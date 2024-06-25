package mk.ukim.finki.izborzvanje.model.NICriteria;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfWork;

@Entity
@Data
@NoArgsConstructor
public class Projects {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private String Title;

    private String fundedBy;

    @ManyToOne
    private NICriteria NIcriteria;

    @Enumerated(EnumType.STRING)
    private TypeOfWork TypeOfWork;
//    @ManyToOne
//    private NICriteria NIcriteria;
//    private String fundedBy;

    private int yearStart;

    private int yearEnd;

    public Projects(String title, String fundedBy, NICriteria NIcriteria,
                    TypeOfWork typeOfWork, int yearStart, int yearEnd) {
        Title = title;
        this.fundedBy = fundedBy;
        this.NIcriteria = NIcriteria;
        TypeOfWork = typeOfWork;
        this.yearStart = yearStart;
        this.yearEnd = yearEnd;
    }
}
