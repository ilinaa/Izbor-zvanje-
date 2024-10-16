package mk.ukim.finki.izborzvanje.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeTerm;
import org.hibernate.Length;

@Entity
@Data
@NoArgsConstructor
public class GeneralTerm {
    @Id
    long id;
    String title;
    @Column(length = 370)
    TypeTerm typeTerm;

    public GeneralTerm(long id, String title, TypeTerm typeTerm) {
        this.id = id;
        this.title = title;
        this.typeTerm = typeTerm;
    }
}
