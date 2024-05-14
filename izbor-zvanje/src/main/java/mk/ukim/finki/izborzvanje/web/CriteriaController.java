package mk.ukim.finki.izborzvanje.web;
import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.Enum.CycleOfStudies;
import mk.ukim.finki.izborzvanje.model.Enum.Semester;
import mk.ukim.finki.izborzvanje.model.Enum.TypeOfClass;
import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.service.CriteriaService;
import mk.ukim.finki.izborzvanje.service.DetailsOfStudiesService;
import mk.ukim.finki.izborzvanje.service.NOCriteriaService;
import mk.ukim.finki.izborzvanje.service.UserService;
import org.springframework.boot.Banner;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
public class CriteriaController {

    private final CriteriaService criteriaService;
    private final DetailsOfStudiesService detailsOfStudiesService;
    private final NOCriteriaService noCriteriaService;
    private final UserService userService;

    public CriteriaController(CriteriaService criteriaService, DetailsOfStudiesService detailsOfStudiesService, NOCriteriaService noCriteriaService, UserService userService) {
        this.criteriaService = criteriaService;
        this.detailsOfStudiesService = detailsOfStudiesService;
        this.noCriteriaService = noCriteriaService;
        this.userService = userService;
    }

    // for home.html
    @GetMapping("/")
    public String showCriteria(Model model) {
        List<Criteria> criteriaList = criteriaService.listAllCriteria();

        model.addAttribute("criteria", criteriaList);

        return "home";
    }

    // post method for sending the id to the details.html


    @GetMapping("/criteria/details")
    public String showEdit(@RequestParam Long criteriaId,Model model) {
        model.addAttribute("criteria", this.criteriaService.findById(criteriaId));
        model.addAttribute("semester", Semester.values());
        model.addAttribute("typeOfClass", TypeOfClass.values());
        return "details";
    }

    @PostMapping("/criteria/{id}")
    public String update(@PathVariable Long id,//criteriaID
                         @RequestParam String yearOfStudies,
                         @RequestParam Semester semester,
                         @RequestParam String subject,
                         @RequestParam TypeOfClass typeOfClass,
                         @RequestParam int numberOfClasses,
                         @RequestParam int numberOfSubjects,
                         @RequestParam String username) {

        Criteria criteria = criteriaService.findById(id);
        User user = userService.create(new User(username));

        this.detailsOfStudiesService.create(criteria,yearOfStudies, semester,subject, typeOfClass, numberOfClasses,numberOfSubjects, user);

        noCriteriaService.create(criteriaService.findById(id), user);
        return "redirect:/";
    }


    }
