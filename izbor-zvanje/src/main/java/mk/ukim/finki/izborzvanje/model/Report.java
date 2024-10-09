package mk.ukim.finki.izborzvanje.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
import mk.ukim.finki.izborzvanje.model.exceptions.ProfessorNotFoundException;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    private String biography;

    private String teaching;

    private  String research;

    @ManyToMany
    private List<Publications> publicationsList;

    @ManyToOne
    private Professor firstCommitteeMember;

    @ManyToOne
    private Professor secondCommitteeMember;

    @ManyToOne
    private Professor thirdCommitteeMember;

    private String professionalWork;
    private String conclusion;

    public Report( String biography, String teaching, String research, List<Publications> publicationsList, Professor firstCommitteeMember, Professor secondCommitteeMember, Professor thirdCommitteeMember, String professionalWork, String conclusion) {
        this.biography = biography;
        this.teaching = teaching;
        this.research = research;
        this.publicationsList = publicationsList;
        this.firstCommitteeMember = firstCommitteeMember;
        this.secondCommitteeMember = secondCommitteeMember;
        this.thirdCommitteeMember = thirdCommitteeMember;
        this.professionalWork = professionalWork;
        this.conclusion = conclusion;
    }
}
