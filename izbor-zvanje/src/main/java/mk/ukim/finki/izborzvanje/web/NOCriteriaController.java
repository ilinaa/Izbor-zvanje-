package mk.ukim.finki.izborzvanje.web;
import mk.ukim.finki.izborzvanje.model.Criteria;

import mk.ukim.finki.izborzvanje.model.Enumerations.Semester;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfClass;

import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.service.CriteriaService;
import mk.ukim.finki.izborzvanje.service.DetailsOfStudiesService;
import mk.ukim.finki.izborzvanje.service.NOCriteriaService;
import mk.ukim.finki.izborzvanje.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/Criteria/NO")
public class NOCriteriaController {

    private final CriteriaService criteriaService;
    private final DetailsOfStudiesService detailsOfStudiesService;
    private final NOCriteriaService noCriteriaService;
    private final UserService userService;

    public NOCriteriaController(CriteriaService criteriaService, DetailsOfStudiesService detailsOfStudiesService, NOCriteriaService noCriteriaService, UserService userService) {
        this.criteriaService = criteriaService;
        this.detailsOfStudiesService = detailsOfStudiesService;
        this.noCriteriaService = noCriteriaService;
        this.userService = userService;
    }

    // for criteria.html
    @GetMapping()
    public String showNOCriteria(@RequestParam(required = false) Long criteriaId, Model model) {
        List<Criteria> criteriaList = criteriaService.listAllNOCriteria();

        if(criteriaId!= null)
        {
            model.addAttribute("criteria", this.criteriaService.findById(criteriaId));
            model.addAttribute("semester", Semester.values());
            model.addAttribute("typeOfClass", TypeOfClass.values());
            model.addAttribute("showDetails", true);
        }
        else {
            model.addAttribute("showDetails", false);
        }
        model.addAttribute("criteriaList", criteriaList);
        model.addAttribute("field", "NO");

        return "no-criteria/no-criteria";
    }

    // post method for sending the id to the details.html


//    @GetMapping("/details")
//    public String showEdit(@RequestParam Long criteriaId,Model model) {
//        model.addAttribute("criteria", this.criteriaService.findById(criteriaId));
//        model.addAttribute("semester", Semester.values());
//        model.addAttribute("typeOfClass", TypeOfClass.values());
//        return "details";
//    }


    @PostMapping("/{id}")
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
