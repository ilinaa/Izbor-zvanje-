package mk.ukim.finki.izborzvanje.model.NICriteria;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.User;


// ---------------------------------- GLAVNA TABELA NI --------------------------------------------
@Entity
@NoArgsConstructor
@Data
public class NICriteria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    @ManyToOne
    private Criteria criteria;

    // @Query
    private double points;


    @ManyToOne
    private User user;

    public NICriteria(Criteria criteria, User user, String name, int points) {
        this.criteria = criteria;
        this.user = user;
    }

}
