package mk.ukim.finki.izborzvanje.web;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.izborzvanje.model.*;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
import mk.ukim.finki.izborzvanje.service.*;
import mk.ukim.finki.izborzvanje.service.NI.PublicationsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/Criteria/Report")
public class ReportController {
    private final PublicationsService publicationsService;
    private final UserService userService;
    private final ReportService reportService;
    private final ProfessorService professorService;
    private final NOCriteriaService noCriteriaService;

    public ReportController(PublicationsService publicationsService, UserService userService, ReportService reportService, ProfessorService professorService, NOCriteriaService noCriteriaService) {
        this.publicationsService = publicationsService;
        this.userService = userService;
        this.reportService = reportService;
        this.professorService = professorService;
        this.noCriteriaService = noCriteriaService;
    }


    @GetMapping()
    public String getReportHomePage(HttpServletRequest req, Model model) {

        String username = req.getRemoteUser();
        User user = userService.findById(username);
        model.addAttribute("niPaperList", publicationsService.findAllPublicationsByUser(user));
        model.addAttribute("professorList", professorService.getAllProfessors());

        return "final-template/report.html";
    }

    @PostMapping("/createReport")
    public String submitReport(HttpServletRequest req,
            @RequestParam String biography,
            @RequestParam String teaching,
            @RequestParam String research,
            @RequestParam Long paperId,
            @RequestParam String paperDescription,
            @RequestParam String firstProfessorId,
            @RequestParam String secondProfessorId,
            @RequestParam String thirdProfessorId,
            @RequestParam String professionalWork,
            @RequestParam String conclusion,
            Model model) {

        List<Publications> publicationsList = new ArrayList<>();

        Publications publication = publicationsService.findById(paperId);
        publication.setDescription(paperDescription);
        publicationsList.add(publication);

        Professor firstProfessor = professorService.getProfessorById(firstProfessorId);
        Professor secondProfessor = professorService.getProfessorById(secondProfessorId);
        Professor thirdProfessor = professorService.getProfessorById(thirdProfessorId);

        String username = req.getRemoteUser();
        User user = userService.findById(username);

        reportService.create(biography, teaching, research, publicationsList, firstProfessor, secondProfessor, thirdProfessor, professionalWork, conclusion, LocalDate.now(), LocalDate.now(), user);

        model.addAttribute("successMessage", "Рефератот e успешно поднесен!");
        return "redirect:/Criteria/Report"; // return to the same form with a success message
    }

    @GetMapping("Export")
    public String ReportToExport(HttpServletRequest req, Model model){
        // add attribute to the model : professor, professor title
        String username = req.getRemoteUser();
        User user = userService.findById(username);

        Professor professorByUsername = professorService.getProfessorById(username);
        if(professorByUsername.getTitle() == ProfessorTitle.ASSOCIATE_PROFESSOR)
          model.addAttribute("professor_title", "вон. проф.");
        else if (professorByUsername.getTitle() == ProfessorTitle.PROFESSOR)
            model.addAttribute("professor_title", "проф.");

        List<NOCriteria> noCriteriaList = noCriteriaService.findByUser(user);
        List<NOCriteria> firstCycleCriteriaList = null;
        List<NOCriteria> secondCycleCriteriaList = null;
        firstCycleCriteriaList = noCriteriaList.stream().filter(noCriteria -> noCriteria.getCriteria().getId() ==1L ).toList();
        model.addAttribute("firstCycleCriteriaList", firstCycleCriteriaList);
        secondCycleCriteriaList = noCriteriaList.stream().filter(noCriteria -> noCriteria.getCriteria().getId() == 2L ).toList();
        model.addAttribute("secondCycleCriteriaList", secondCycleCriteriaList);

        model.addAttribute("professor_name", professorByUsername.getName());
        return "final-template/ReportToExport.html";
    }
}
