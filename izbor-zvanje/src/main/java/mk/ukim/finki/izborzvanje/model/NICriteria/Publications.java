package mk.ukim.finki.izborzvanje.model.NICriteria;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfThesis;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfWork;
import mk.ukim.finki.izborzvanje.model.Professor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Publications {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private String  authors;
    @ManyToOne
    private NICriteria NIcriteria;

    private  String  Title;

    private int year;
    @Enumerated(EnumType.STRING)
    private TypeOfThesis TypeOfThesis;

    private String locationName;

    private String WhereName;

    @Enumerated(EnumType.STRING)
    private TypeOfWork TypeOfWork;


    private int NoOfAuthors;
}
