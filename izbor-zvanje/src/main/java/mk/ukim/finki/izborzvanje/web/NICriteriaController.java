package mk.ukim.finki.izborzvanje.web;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.Enumerations.Semester;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfClass;
import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
import mk.ukim.finki.izborzvanje.model.NICriteria.NICriteria;
import mk.ukim.finki.izborzvanje.model.NICriteria.Projects;
import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
import mk.ukim.finki.izborzvanje.model.Student;
import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.service.CriteriaService;
import mk.ukim.finki.izborzvanje.service.NI.MentoringService;
import mk.ukim.finki.izborzvanje.service.NI.NICriteriaService;
import mk.ukim.finki.izborzvanje.service.NI.ProjectsService;
import mk.ukim.finki.izborzvanje.service.NI.PublicationsService;
import mk.ukim.finki.izborzvanje.service.StudentService;
import mk.ukim.finki.izborzvanje.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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

    private final StudentService studentService;

    public NICriteriaController(CriteriaService criteriaService, UserService userService, NICriteriaService niCriteriaService,
                                MentoringService mentoringService, PublicationsService publicationsService,
                                ProjectsService projectsService, StudentService studentService) {
        this.criteriaService = criteriaService;
        this.userService = userService;
        this.niCriteriaService = niCriteriaService;
        this.mentoringService = mentoringService;
        this.publicationsService = publicationsService;
        this.projectsService = projectsService;
        this.studentService = studentService;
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
    @PostMapping("/{criteriaId}")
    public String addMentoring(HttpServletRequest req,
                               @PathVariable Long criteriaId,
                               @RequestParam String index,
                               @RequestParam String name,
                               @RequestParam String lastName,
                               @RequestParam String title) {


        // Retrieve the logged-in user
        String username = req.getRemoteUser();
        User user = userService.findById(username);

        // Find or create the corresponding NI Criteria object

        NICriteria niCriteria = niCriteriaService.findByCriteriaAndUser(criteriaId, user);
        if (niCriteria == null) {
            // Handle case where NI Criteria is not found
            // You may want to redirect to an error page or handle it based on your application logic
            return "redirect:/error";
        }

        // Create a new Mentoring object
        Student student = new Student(index, name, lastName);
        studentService.save(student);
        Mentoring mentoring = new Mentoring(student, niCriteria, title);

        // Save the Mentoring object
        mentoringService.save(mentoring);

        // Redirect back to the mentoring details page with updated data
        return "redirect:/Criteria/NI?criteriaId=" + criteriaId;
    }


    @PostMapping("/edit/{criteriaId}/{niCriteriaId}")
    public String editMentoring(@PathVariable Long criteriaId,
                                @PathVariable Long niCriteriaId,
                                @RequestParam String name,
                                @RequestParam String lastName,
                                @RequestParam String title,
                                RedirectAttributes redirectAttributes) {

        Mentoring mentoring = mentoringService.findById(niCriteriaId);
        if (mentoring == null) {
            return "redirect:/error";
        }

        Student student = mentoring.getStudent();
        student.setName(name);
        student.setLastName(lastName);
        mentoring.setTitle(title);

        studentService.save(student);
        mentoringService.save(mentoring);

        redirectAttributes.addFlashAttribute("message", "Mentoring details successfully saved!");

        return "redirect:/Criteria/NI?criteriaId=" + criteriaId;
    }


}
