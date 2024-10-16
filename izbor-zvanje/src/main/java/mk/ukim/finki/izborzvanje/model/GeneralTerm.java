package mk.ukim.finki.izborzvanje.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeTerm;

@Entity
@Data
@NoArgsConstructor
public class GeneralTerm {
    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;
    String title;
    TypeTerm typeTerm;

    public GeneralTerm(long id, String title, TypeTerm typeTerm) {
        this.id = id;
        this.title = title;
        this.typeTerm = typeTerm;
    }
}
