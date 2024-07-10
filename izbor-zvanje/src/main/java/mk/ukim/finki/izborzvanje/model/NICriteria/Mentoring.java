package mk.ukim.finki.izborzvanje.model.NICriteria;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.Enumerations.StudyCycle;
import mk.ukim.finki.izborzvanje.model.Student;

@Entity
@Data
@NoArgsConstructor
public class Mentoring {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private Student student ;

    @ManyToOne
    private NICriteria NIcriteria;

    private  String  Title;




    public Mentoring(Student student, NICriteria NIcriteria, String title) {
        this.student = student;
        this.NIcriteria = NIcriteria;
        Title = title;

    }


    public NICriteria getNiCriteria() {
        return NIcriteria;
    }




}