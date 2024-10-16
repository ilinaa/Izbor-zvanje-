package mk.ukim.finki.izborzvanje.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
import mk.ukim.finki.izborzvanje.model.exceptions.ProfessorNotFoundException;
import org.springframework.web.bind.annotation.RequestParam;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;
    @Column(columnDefinition="text", length=10485760)
    private String biography;
    @Column(columnDefinition="text", length=10485760)
    private String teaching;
    @Column(columnDefinition="text", length=10485760)
    private  String research;

    @ManyToMany
    private List<Publications> publicationsList;

    @ManyToOne
    private Professor firstCommitteeMember;

    @ManyToOne
    private Professor secondCommitteeMember;

    @ManyToOne
    private Professor thirdCommitteeMember;
    @Column(columnDefinition="text", length=10485760)
    private String professionalWork;
    @Column(columnDefinition="text", length=10485760)
    private String conclusion;

    @ManyToOne
    private User user;

    private LocalDateTime dateCreated;
    private LocalDate dateCompetition;
    private LocalDate dateDecision;


    public Report( String biography, String teaching, String research, List<Publications> publicationsList, Professor firstCommitteeMember, Professor secondCommitteeMember, Professor thirdCommitteeMember, String professionalWork, String conclusion, LocalDate dateCompetition, LocalDate dateDecision, User user) {
        this.biography = biography;
        this.teaching = teaching;
        this.research = research;
        this.publicationsList = publicationsList;
        this.firstCommitteeMember = firstCommitteeMember;
        this.secondCommitteeMember = secondCommitteeMember;
        this.thirdCommitteeMember = thirdCommitteeMember;
        this.professionalWork = professionalWork;
        this.conclusion = conclusion;
        this.dateCompetition = dateCompetition;
        this.dateDecision = dateDecision;
        this.user = user;
        this.dateCreated = LocalDateTime.now();
    }
}
