package mk.ukim.finki.izborzvanje.service;

import mk.ukim.finki.izborzvanje.model.*;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfClass;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;

import java.time.LocalDate;
import java.util.List;

public interface ReportService {

    List<Report> listAllReport();
    List<Report> findByUser(User user);
    Report findById(Long id);
    Report create(User user);

    Report create(String biography, String teaching, String research, List<Publications> publicationsList, Professor firstCommitteeMember, Professor secondCommitteeMember, Professor thirdCommitteeMember, String professionalWork, String conclusion, LocalDate dateCompetition, LocalDate dateDecision, User user);
    Report edit(Long reportId, String biography, String teaching, String research,  List<Publications> publicationsList,Professor firstCommitteeMember, Professor secondCommitteeMember, Professor thirdCommitteeMember, String professionalWork, String conclusion, LocalDate dateCompetition, LocalDate dateDecision);

    Report delete(Long reportId);
    void addToList(Long reportId, Publications publications);
    void addToReport(Long reportId, String biography, String teaching, String research, Professor firstCommitteeMember, Professor secondCommitteeMember, Professor thirdCommitteeMember, String professionalWork, String conclusion, LocalDate dateCompetition, LocalDate dateDecision, User user);
}
