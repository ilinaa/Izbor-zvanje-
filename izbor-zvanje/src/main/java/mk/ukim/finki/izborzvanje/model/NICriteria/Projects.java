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

    @Enumerated(EnumType.STRING)
    private TypeOfWork TypeOfWork;
    @ManyToOne
    private NICriteria NIcriteria;
    private String fundedBy;

    private int yearStart;

    private int yearEnd;




}
