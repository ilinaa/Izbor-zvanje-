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

    private String publicationMedium;

    @Enumerated(EnumType.STRING)
    private TypeOfWork TypeOfWork;

    private int NoOfAuthors;

    public Publications(String authors, String title, int year, TypeOfThesis typeOfThesis, String locationName,
                        String publicationMedium, NICriteria NIcriteria, TypeOfWork typeOfWork, int noOfAuthors) {
        this.authors = authors;
        Title = title;
        this.year = year;
        TypeOfThesis = typeOfThesis;
        this.locationName = locationName;
        this.publicationMedium = publicationMedium;
        this.NIcriteria = NIcriteria;
        TypeOfWork = typeOfWork;
        NoOfAuthors = noOfAuthors;
    }

    public Publications(String authors, String Title, int year, String locationName, int NoOfAuthors, NICriteria NIcriteria) {
        this.authors = authors;
        this.Title = Title;
        this.year = year;
        this.locationName = locationName;

        this.NIcriteria = NIcriteria;

        this.NoOfAuthors = NoOfAuthors;
    }
}