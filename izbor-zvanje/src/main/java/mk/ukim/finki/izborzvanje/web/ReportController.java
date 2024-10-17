package mk.ukim.finki.izborzvanje.web;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.izborzvanje.model.*;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
import mk.ukim.finki.izborzvanje.service.*;
import mk.ukim.finki.izborzvanje.service.NI.MentoringService;
import mk.ukim.finki.izborzvanje.service.NI.ProjectsService;
import mk.ukim.finki.izborzvanje.service.NI.PublicationsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/Criteria/Report")
public class ReportController {
    private final MentoringService mentoringService;
    private final PublicationsService publicationsService;
    private final ProjectsService projectsService;
    private final SPCriteriaService spCriteriaService;
    private final UserService userService;
    private final ReportService reportService;
    private final ProfessorService professorService;
    private final NOCriteriaService noCriteriaService;

    public ReportController(MentoringService mentoringService, PublicationsService publicationsService, ProjectsService projectsService, SPCriteriaService spCriteriaService, UserService userService, ReportService reportService, ProfessorService professorService, NOCriteriaService noCriteriaService) {
        this.mentoringService = mentoringService;
        this.publicationsService = publicationsService;
        this.projectsService = projectsService;
        this.spCriteriaService = spCriteriaService;
        this.userService = userService;
        this.reportService = reportService;
        this.professorService = professorService;
        this.noCriteriaService = noCriteriaService;
    }

    @GetMapping()
    public String getReportHomePage(HttpServletRequest req,
                                    @RequestParam(required = false) Long reportId,
                                    @RequestParam(required = false) Boolean isAssociateProfessor,
                                    Model model) {

        String username = req.getRemoteUser();
        User user = userService.findById(username);
        model.addAttribute("niPaperList", publicationsService.findAllPublicationsByUser(user));
        model.addAttribute("professorList", professorService.getAllProfessors());
        Report report;
        if(reportId!=null){
            report = reportService.findById(reportId);
            model.addAttribute("report", reportService.findById(reportId));
        }
        else{
            report = reportService.create(user);
        }
        model.addAttribute("reportId", report.getId());
        return "final-template/report.html";
    }

    @PostMapping("/Papers/{reportId}")
    public String submitPaperWithDescription(HttpServletRequest req,
                               @RequestParam Long paperId,
                               @PathVariable Long reportId,
                               @RequestParam String paperDescription,
                               RedirectAttributes redirectAttributes,
                               Model model) {

        publicationsService.createDescriptionForPublication(paperId,paperDescription);
        Publications publication = publicationsService.findById(paperId);
        reportService.addToList(reportId,publication);

        redirectAttributes.addFlashAttribute("successMessage", "Успешно внесовте труд со опис во рефератот!");

        return "redirect:/Criteria/Report?reportId=" + reportId; // return to the same form with a success message
    }

    @PostMapping("/createReport/{reportId}")
    public String submitReport(HttpServletRequest req,
            @PathVariable Long reportId,
            @RequestParam String biography,
            @RequestParam String teaching,
            @RequestParam String research,
            @RequestParam String firstProfessorId,
            @RequestParam String secondProfessorId,
            @RequestParam String thirdProfessorId,
            @RequestParam String professionalWork,
            @RequestParam String conclusion,
                               @RequestParam("dateCompetition") String dateCompetition,
                               @RequestParam("dateDecision") String dateDecision,
                               RedirectAttributes redirectAttributes) {

        Professor firstProfessor = professorService.getProfessorById(firstProfessorId);
        Professor secondProfessor = professorService.getProfessorById(secondProfessorId);
        Professor thirdProfessor = professorService.getProfessorById(thirdProfessorId);

        String username = req.getRemoteUser();
        User user = userService.findById(username);

        LocalDate competitionDate = LocalDate.parse(dateCompetition);
        LocalDate decisionDate = LocalDate.parse(dateDecision);
        reportService.addToReport(reportId, biography, teaching, research, firstProfessor, secondProfessor, thirdProfessor, professionalWork, conclusion, competitionDate, decisionDate, user);

        redirectAttributes.addFlashAttribute("successMessage", "Успешно поднесен реферат!");
        return "redirect:/Criteria/MyReports";
    }

    @PostMapping("/editReport/{reportId}")
    public String editReport(@PathVariable Long reportId,
                             @RequestParam String biography,
                             @RequestParam String teaching,
                             @RequestParam String research,
                             @RequestParam String firstProfessorId,
                             @RequestParam String secondProfessorId,
                             @RequestParam String thirdProfessorId,
                             @RequestParam String professionalWork,
                             @RequestParam String conclusion,
                             @RequestParam String dateCompetition,
                             @RequestParam String dateDecision,
                           RedirectAttributes redirectAttributes){
        List<Publications> publicationsList = new ArrayList<>();

        Professor firstProfessor = professorService.getProfessorById(firstProfessorId);
        Professor secondProfessor = professorService.getProfessorById(secondProfessorId);
        Professor thirdProfessor = professorService.getProfessorById(thirdProfessorId);

        LocalDate competitionDate = LocalDate.parse(dateCompetition);
        LocalDate decisionDate = LocalDate.parse(dateDecision);

        reportService.edit(reportId, biography, teaching, research, publicationsList, firstProfessor, secondProfessor, thirdProfessor, professionalWork, conclusion, competitionDate, decisionDate);
        redirectAttributes.addFlashAttribute("editMessage", "Успешно променет реферат!");
        return "redirect:/Criteria/MyReports";
    }

    @GetMapping("/Export/{id}")
    public String ReportToExport(@PathVariable("id") Long reportId, HttpServletRequest req, Model model) {
        model.addAttribute("professorList", professorService.getAllProfessors());

        Report report = reportService.findById(reportId);
        String username = req.getRemoteUser();
        User user = userService.findById(username);
        double spPoints = 0, noPoints = 0, niPoints = 0;

        List<CriteriaDto> noCriteriaListP = noCriteriaService.calculateCriteriaPointsByUser(username);
        noPoints = noCriteriaListP.stream().mapToDouble(p -> p.points).sum();

        List<CriteriaDto> niCriteriaListP = mentoringService.calculateCriteriaPointsByUser(username);
        niCriteriaListP.addAll(publicationsService.calculatePublishingPoints(username));
        niCriteriaListP.addAll(projectsService.calculateProjectPoints(username));
        niPoints = niCriteriaListP.stream().mapToDouble(p -> p.points).sum();

        List<CriteriaDto> spCriteriaListFalse = spCriteriaService.calculateCriteriaPointsByUser(username)
                .stream().filter(s -> !s.activitiesOfWiderInterest).toList();

        List<CriteriaDto> spCriteriaListTrue = spCriteriaService.calculateCriteriaPointsByUser(username)
                .stream().filter(s -> s.activitiesOfWiderInterest).toList();
        spPoints = spCriteriaService.calculateCriteriaPointsByUser(username).stream().mapToDouble(p -> p.points).sum();

        Professor firstCommitteeMembertitle = report.getFirstCommitteeMember();
        if (firstCommitteeMembertitle.getTitle() == ProfessorTitle.ASSOCIATE_PROFESSOR)
            model.addAttribute("firstCommitteeMember_title", "вондреден професор");
        else if (firstCommitteeMembertitle.getTitle() == ProfessorTitle.PROFESSOR)
            model.addAttribute("firstCommitteeMember_title", "професор");
        else if (firstCommitteeMembertitle.getTitle() == ProfessorTitle.ASSISTANT_PROFESSOR)
            model.addAttribute("firstCommitteeMember_title", "асистент");

        Professor secondCommitteeMembertitle = report.getSecondCommitteeMember();
        if (secondCommitteeMembertitle.getTitle() == ProfessorTitle.ASSOCIATE_PROFESSOR)
            model.addAttribute("secondCommitteeMember_title", "вондреден професор");
        else if (secondCommitteeMembertitle.getTitle() == ProfessorTitle.PROFESSOR)
            model.addAttribute("secondCommitteeMember_title", "професор");
        else if (secondCommitteeMembertitle.getTitle() == ProfessorTitle.ASSISTANT_PROFESSOR)
            model.addAttribute("secondCommitteeMember_title", "асистент");

        Professor thirdCommitteeMembertitle = report.getThirdCommitteeMember();
        if (thirdCommitteeMembertitle.getTitle() == ProfessorTitle.ASSOCIATE_PROFESSOR)
            model.addAttribute("thirdCommitteeMember_title", "вондреден професор");
        else if (thirdCommitteeMembertitle.getTitle() == ProfessorTitle.PROFESSOR)
            model.addAttribute("thirdCommitteeMember_title", "професор");
        else if (thirdCommitteeMembertitle.getTitle() == ProfessorTitle.ASSISTANT_PROFESSOR)
            model.addAttribute("thirdCommitteeMember_title", "асистент");

        Professor professorByUsername = professorService.getProfessorById(username);
        if (professorByUsername.getTitle() == ProfessorTitle.ASSOCIATE_PROFESSOR)
            model.addAttribute("professor_title", "вон. проф.");
        else if (professorByUsername.getTitle() == ProfessorTitle.PROFESSOR)
            model.addAttribute("professor_title", "проф.");

        List<NOCriteria> noCriteriaList = noCriteriaService.findByUser(user);
        List<NOCriteria> firstCycleCriteriaList = noCriteriaList.stream()
                .filter(noCriteria -> noCriteria.getCriteria().getId() == 1L).toList();
        model.addAttribute("firstCycleCriteriaList", firstCycleCriteriaList);

        List<NOCriteria> secondCycleCriteriaList = noCriteriaList.stream()
                .filter(noCriteria -> noCriteria.getCriteria().getId() == 2L).toList();
        model.addAttribute("secondCycleCriteriaList", secondCycleCriteriaList);

        model.addAttribute("noCriteriaList", noCriteriaListP);
        model.addAttribute("niCriteriaList", niCriteriaListP);
        model.addAttribute("spCriteriaListFalse", spCriteriaListFalse);
        model.addAttribute("spCriteriaListTrue", spCriteriaListTrue);
        model.addAttribute("noPoints", Math.round(noPoints * 100.0) / 100.0);
        model.addAttribute("niPoints", Math.round(niPoints* 100.0) / 100.0);
        model.addAttribute("spPoints", Math.round(spPoints* 100.0) / 100.0);
        model.addAttribute("totalPoints", Math.round((noPoints+niPoints+spPoints)* 100.0) / 100.0);
        model.addAttribute("professor_name", professorByUsername.getName());
        model.addAttribute("report", report);

        return "final-template/ReportToExport.html";
    }

}
