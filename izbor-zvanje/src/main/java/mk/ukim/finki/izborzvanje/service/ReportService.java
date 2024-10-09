package mk.ukim.finki.izborzvanje.service;

import mk.ukim.finki.izborzvanje.model.*;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfClass;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;

import java.util.List;

public interface ReportService {

    List<Report> listAllReport();
    Report findById(Long id);

    Report create(String biography, String teaching, String research, List<Publications> publicationsList, Professor firstCommitteeMember, Professor secondCommitteeMember, Professor thirdCommitteeMember, String professionalWork, String conclusion);
    Report edit(Long reportId, String biography, String teaching, String research,  List<Publications> publicationsList,Professor firstCommitteeMember, Professor secondCommitteeMember, Professor thirdCommitteeMember, String professionalWork, String conclusion);

}
