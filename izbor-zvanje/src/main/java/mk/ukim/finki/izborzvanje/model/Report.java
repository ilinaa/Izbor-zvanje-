package mk.ukim.finki.izborzvanje.model;
import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
import mk.ukim.finki.izborzvanje.model.exceptions.ProfessorNotFoundException;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Entity
@Data
@RequiredArgsConstructor
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    private String biography;

    private String teaching;

    private  String research;

    @ManyToMany
    private List<Publications> publicationsList;

    @ManyToMany
    private List<Professor> committeeMembers;

    private String professionalWork;
    private String conclusion;

    @ManyToOne
    private User user;

    public Report(String biography, String teaching, String research, List<Publications> publicationsList, List<Professor> committeeMembers, String professionalWork, String conclusion, User user) {
        this.biography = biography;
        this.teaching = teaching;
        this.research = research;
        this.publicationsList = publicationsList;
        this.committeeMembers = committeeMembers;
        this.professionalWork = professionalWork;
        this.conclusion = conclusion;
        this.user = user;
    }
}
