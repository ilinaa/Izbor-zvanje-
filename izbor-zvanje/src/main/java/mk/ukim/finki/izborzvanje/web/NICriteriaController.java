package mk.ukim.finki.izborzvanje.web;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.Enumerations.Semester;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfClass;
import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
import mk.ukim.finki.izborzvanje.model.NICriteria.Projects;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
import mk.ukim.finki.izborzvanje.service.CriteriaService;
import mk.ukim.finki.izborzvanje.service.NI.MentoringService;
import mk.ukim.finki.izborzvanje.service.NI.NICriteriaService;
import mk.ukim.finki.izborzvanje.service.NI.ProjectsService;
import mk.ukim.finki.izborzvanje.service.NI.PublicationsService;
import mk.ukim.finki.izborzvanje.service.NOCriteriaService;
import mk.ukim.finki.izborzvanje.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/Criteria/NI")
public class NICriteriaController {
    private final CriteriaService criteriaService;
    private final UserService userService;
    private final NICriteriaService niCriteriaService;
    private final MentoringService mentoringService;
    private final PublicationsService publicationsService;
    private final ProjectsService projectsService;

    public NICriteriaController(CriteriaService criteriaService, UserService userService, NICriteriaService niCriteriaService,
                                MentoringService mentoringService, PublicationsService publicationsService,
                                ProjectsService projectsService) {
        this.criteriaService = criteriaService;
        this.userService = userService;
        this.niCriteriaService = niCriteriaService;
        this.mentoringService = mentoringService;
        this.publicationsService = publicationsService;
        this.projectsService = projectsService;
    }

    @GetMapping()
    public String showNICriteria(@RequestParam(required = false) Long criteriaId, Model model) {
        List<Criteria> criteriaList = criteriaService.listAllNICriteria();
        model.addAttribute("criteriaList", criteriaList);
        model.addAttribute("field", "NI");
        if (criteriaId != null) {
            model.addAttribute("criteria", this.criteriaService.findById(criteriaId));
            model.addAttribute("showDetails", true);
        }
        System.out.println("Returning criteria page");
        return "criteria";
    }
}