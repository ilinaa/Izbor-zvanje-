package mk.ukim.finki.izborzvanje.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import mk.ukim.finki.izborzvanje.model.Enumerations.StudyCycle;
import org.hibernate.Hibernate;

import java.util.List;
import java.util.Objects;

@Getter
@Setter
@ToString
@NoArgsConstructor
@Entity
public class JoinedSubject extends TrackedHistoryEntity {

    @Id
    private String abbreviation;

    @Column(length = 1000)
    private String name;

    private String codes;

    @Enumerated(EnumType.STRING)
    private SemesterType semesterType;

    @ManyToOne
    private Subject mainSubject;


    private Integer weeklyLecturesClasses;

    private Integer weeklyAuditoriumClasses;

    private Integer weeklyLabClasses;

    @Enumerated(EnumType.STRING)
    private StudyCycle cycle;

    @Column(length = 4_000)
    private String validationMessage;

    public JoinedSubject(String id, String name, String codes, SemesterType semesterType,
                         Subject mainSubject, Integer weeklyLecturesClasses, Integer weeklyAuditoriumClasses,
                         Integer weeklyLabClasses, StudyCycle cycle, String validationMessage) {
        this.abbreviation = id;
        this.name = name;
        this.codes = codes;
        this.semesterType = semesterType;
        this.mainSubject = mainSubject;
        this.weeklyLecturesClasses = weeklyLecturesClasses;
        this.weeklyAuditoriumClasses = weeklyAuditoriumClasses;
        this.weeklyLabClasses = weeklyLabClasses;
        this.cycle = cycle;
        this.validationMessage = validationMessage;
    }

    @Transient
    public List<String> codesList() {
        return codes != null ? List.of(codes.split(";")).stream().map(String::trim).toList() : List.of();
    }

    @Transient
    public String displayName() {
        return String.format("%s [%s] (%d+%d+%d)", name, abbreviation, weeklyLecturesClasses, weeklyAuditoriumClasses, weeklyLabClasses);
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        JoinedSubject other = (JoinedSubject) o;
        return getAbbreviation() != null && Objects.equals(getAbbreviation(), other.getAbbreviation());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}