package mk.ukim.finki.izborzvanje.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import mk.ukim.finki.izborzvanje.model.Enum.CycleOfStudies;
import mk.ukim.finki.izborzvanje.model.Enum.Semester;
import mk.ukim.finki.izborzvanje.model.Enum.TypeOfClass;

@Entity
@Data
@NoArgsConstructor
public class DetailsOfStudies{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    private Criteria criteria;

    private String schoolYear;

    @Enumerated(EnumType.STRING)
    private Semester semester;

    private String subject;

    @Enumerated(EnumType.STRING)
    private TypeOfClass typeOfClass;
    private int numberOfClasses;
    private int students;
    private int consultations;//will be calculated with query, no.Students*0.002
//    private int points;//also query
//    private double studentsForMentorship;
//    private String nameOfWorkTitle; // delo
//    private String nameOfSubject;

    @ManyToOne
    private User user;

    public DetailsOfStudies(Criteria criteria, String schoolYear, Semester semester, String subject, TypeOfClass typeOfClass, int numberOfClasses, int students, User user) {
        this.criteria = criteria;
        this.schoolYear = schoolYear;
        this.semester = semester;
        this.subject = subject;
        this.typeOfClass = typeOfClass;
        this.numberOfClasses = numberOfClasses;
        this.students = students;
        this.user = user;
    }
}
