package mk.ukim.finki.izborzvanje.service.impl;

import jakarta.persistence.ManyToOne;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
import mk.ukim.finki.izborzvanje.model.Professor;
import mk.ukim.finki.izborzvanje.model.Report;
import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.model.exceptions.InvalidReportIdException;
import mk.ukim.finki.izborzvanje.repository.ReportRepository;
import mk.ukim.finki.izborzvanje.service.ReportService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {
    private final ReportRepository reportRepository;

    public ReportServiceImpl(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    @Override
    public List<Report> listAllReport() {
        return reportRepository.findAll();
    }

    @Override
    public List<Report> findByUser(User user) {
        return reportRepository.findByUser(user);
    }

    @Override
    public Report findById(Long id) {
        return reportRepository.findById(id).orElseThrow(InvalidReportIdException::new);
    }

    @Override
    public Report create(String biography, String teaching, String research, List<Publications> publicationsList,
                         Professor firstCommitteeMember, Professor secondCommitteeMember, Professor thirdCommitteeMember, String professionalWork, String conclusion, LocalDate dateCompetition, LocalDate dateDecision, User user) {
        return reportRepository.save(new Report
                (biography,teaching,research,publicationsList,firstCommitteeMember,secondCommitteeMember,thirdCommitteeMember, professionalWork,conclusion, dateCompetition, dateDecision, user));
    }


    @Override
    public Report edit(Long reportId, String biography, String teaching, String research,  List<Publications> publicationsList, Professor firstCommitteeMember, Professor secondCommitteeMember, Professor thirdCommitteeMember, String professionalWork, String conclusion) {
        Report report = this.findById(reportId);

        report.setBiography(biography);
        report.setTeaching(teaching);
        report.setResearch(research);
        report.setPublicationsList(publicationsList);
        report.setFirstCommitteeMember(firstCommitteeMember);
        report.setSecondCommitteeMember(secondCommitteeMember);
        report.setThirdCommitteeMember(thirdCommitteeMember);
        report.setProfessionalWork(professionalWork);
        report.setConclusion(conclusion);

        return reportRepository.save(report);
    }
}
