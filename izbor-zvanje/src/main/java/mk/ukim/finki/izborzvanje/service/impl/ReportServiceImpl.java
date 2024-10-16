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
    public Report create(User user) {
        Report report = new Report();
        report.setUser(user);
        return reportRepository.save(report);
    }

    @Override
    public Report create(String biography, String teaching, String research, List<Publications> publicationsList,
                         Professor firstCommitteeMember, Professor secondCommitteeMember, Professor thirdCommitteeMember, String professionalWork, String conclusion, LocalDate dateCompetition, LocalDate dateDecision, User user) {
        return reportRepository.save(new Report
                (biography,teaching,research,publicationsList,firstCommitteeMember,secondCommitteeMember,thirdCommitteeMember, professionalWork,conclusion, dateCompetition, dateDecision, user));
    }


    @Override
    public Report edit(Long reportId, String biography, String teaching, String research,  List<Publications> publicationsList, Professor firstCommitteeMember, Professor secondCommitteeMember, Professor thirdCommitteeMember, String professionalWork, String conclusion,  LocalDate dateCompetition, LocalDate dateDecision) {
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
        report.setDateCompetition(dateCompetition);
        report.setDateDecision(dateDecision);

        return reportRepository.save(report);
    }

    @Override
    public Report delete(Long reportId) {
        Report report = this.findById(reportId);
        reportRepository.delete(report);
        return report;
    }

    @Override
    public void addToList(Long reportId, Publications publications) {
        Report report = this.findById(reportId);
        List<Publications> publicationsList = report.getPublicationsList();
        publicationsList.add(publications);
        report.setPublicationsList(publicationsList);
        reportRepository.save(report);
    }

    @Override
    public void addToReport(Long reportId, String biography, String teaching, String research, Professor firstCommitteeMember, Professor secondCommitteeMember, Professor thirdCommitteeMember, String professionalWork, String conclusion, LocalDate dateCompetition, LocalDate dateDecision, User user) {
        Report report = this.findById(reportId);
        report.setBiography(biography);
        report.setTeaching(teaching);
        report.setResearch(research);
        report.setFirstCommitteeMember(firstCommitteeMember);
        report.setSecondCommitteeMember(secondCommitteeMember);
        report.setThirdCommitteeMember(thirdCommitteeMember);
        report.setProfessionalWork(professionalWork);
        report.setConclusion(conclusion);
        report.setDateCompetition(dateCompetition);
        report.setDateDecision(dateDecision);
        reportRepository.save(report);
    }
}
