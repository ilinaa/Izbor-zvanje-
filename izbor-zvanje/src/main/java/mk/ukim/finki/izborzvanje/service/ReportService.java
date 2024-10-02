package mk.ukim.finki.izborzvanje.service;

import mk.ukim.finki.izborzvanje.model.*;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfClass;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;

import java.util.List;

public interface ReportService {

    List<Report> listAllReport();
    Report findById(Long id);

    List<Report> findByUser(User user);

    Report create(String biography, String teaching, String research, List<Publications> publicationsList, List<Professor> committeeMembers, String professionalWork, String conclusion, User user);
    Report edit(Long reportId, String biography, String teaching, String research,  List<Publications> publicationsList, List<Professor> committeeMembers, String professionalWork, String conclusion);

}
