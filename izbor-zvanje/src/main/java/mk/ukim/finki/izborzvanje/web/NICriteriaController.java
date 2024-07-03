package mk.ukim.finki.izborzvanje.web;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.Enumerations.Semester;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfClass;
import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
import mk.ukim.finki.izborzvanje.model.NICriteria.Projects;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.service.CriteriaService;
import mk.ukim.finki.izborzvanje.service.NI.MentoringService;
import mk.ukim.finki.izborzvanje.service.NI.NICriteriaService;
import mk.ukim.finki.izborzvanje.service.NI.ProjectsService;
import mk.ukim.finki.izborzvanje.service.NI.PublicationsService;
import mk.ukim.finki.izborzvanje.service.NOCriteriaService;
import mk.ukim.finki.izborzvanje.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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
    public String showNICriteria(HttpServletRequest req, @RequestParam(required = false) Long criteriaId, Model model) {
        List<Criteria> criteriaList = criteriaService.listAllNICriteria();
        model.addAttribute("criteriaList", criteriaList);
        model.addAttribute("field", "NI");
        model.addAttribute("specifics", "/ni-criteria/ni-specifics.html");
        if (criteriaId != null) {
            model.addAttribute("criteria", this.criteriaService.findById(criteriaId));
            model.addAttribute("showDetails", true);

        }

        if(criteriaId != null) {
            if (criteriaId == 31) {
                String username = req.getRemoteUser();
                User user = userService.findById(username);
                Long niId = niCriteriaService.findByCriteriaAndUser(criteriaId,user).getId();
                if (mentoringService.findByCriteriaId(niId) != null) {
                    List<Mentoring> mentoring = mentoringService.findByCriteriaId(niId);
                    if (mentoring != null) {
                        model.addAttribute("mentoring", mentoring);
                    }

                    model.addAttribute("criteriaDetails", "/ni-criteria/mentoring.html");
                }
            }

            System.out.println("Returning criteria page");
        }
        return "criteria";
    }
//    @PostMapping("{selectedCriteriaId}")
//    public String selectCriteria(@PathVariable Long selectedCriteriaId, Model model) {
//        Criteria selectedCriteria = criteriaService.findById(selectedCriteriaId);
//        model.addAttribute("criteria", selectedCriteria);
//
//
//        if (selectedCriteriaId >=1 ) {
//
//            model.addAttribute("mentoring", mentoring);
//            return "ni-criteria/mentoring";
//        } else if(selectedCriteriaId >=5 || selectedCriteriaId <=9){
//
//            model.addAttribute("projects", projects);
//            return "ni-criteria/projects";
//        }
//        else {
//
//            model.addAttribute("publications", publications);
//            return "ni-criteria/publications";
//        }
 //   }
}