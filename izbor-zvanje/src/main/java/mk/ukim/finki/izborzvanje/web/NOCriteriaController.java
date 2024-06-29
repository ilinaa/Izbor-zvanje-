package mk.ukim.finki.izborzvanje.web;

import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.model.Enumerations.Semester;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfClass;
import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.service.CriteriaService;
import mk.ukim.finki.izborzvanje.service.NOCriteriaService;
import mk.ukim.finki.izborzvanje.service.UserService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/Criteria/NO")
public class NOCriteriaController {

    private final CriteriaService criteriaService;
    private final NOCriteriaService noCriteriaService;
    private final UserService userService;

    public NOCriteriaController(CriteriaService criteriaService, @Qualifier("NOCriteriaServiceImpl") NOCriteriaService noCriteriaService, UserService userService) {
        this.criteriaService = criteriaService;
        this.noCriteriaService = noCriteriaService;
        this.userService = userService;
    }

    @GetMapping()
    public String showNOCriteria(@RequestParam(required = false) Long criteriaId, Model model) {
        List<Criteria> criteriaList = criteriaService.listAllNOCriteria();
        List<Criteria> memberCriteriaList = null;
        List<Criteria> teachingCriteriaList = null;
        List<Criteria> workCriteriaList = null;

        // Limit the criteria list to the first three elements
        if (criteriaList.size() > 3) {
            teachingCriteriaList = criteriaList.subList(0, 3);
            memberCriteriaList = criteriaList.subList(9,15);
            workCriteriaList = criteriaList.subList(15,29);
        }

        if (criteriaId != null) {
            model.addAttribute("criteria", this.criteriaService.findById(criteriaId));
            model.addAttribute("semesterOptions", Semester.values()); // Pass Semester enum values
            model.addAttribute("typeOfClassOptions", TypeOfClass.values());
            model.addAttribute("criteriaDetails", "1.html");
            model.addAttribute("showDetails", true);
        } else {
            model.addAttribute("showDetails", false);
        }
        model.addAttribute("criteriaList", teachingCriteriaList);
        model.addAttribute("field", "NO");
        model.addAttribute("memberCriteriaList", memberCriteriaList);
        model.addAttribute("workCriteriaList", workCriteriaList);
        model.addAttribute("specifics", "/no-criteria/no-specifics.html");

        return "criteria";
    }

    @PostMapping("/add")
    public String saveCriteria(
            @RequestParam("username") List<String> usernames,
            @RequestParam("yearOfStudies") List<String> yearOfStudiesList,
            @RequestParam("semester") List<Semester> semesters,
            @RequestParam("subject") List<String> subjects,
            @RequestParam("typeOfClass") List<TypeOfClass> typeOfClasses,
            @RequestParam("numberOfClasses") List<Integer> numberOfClassesList,
            @RequestParam("numberOfStudents") List<Integer> numberOfStudentsList) {

        for (int i = 0; i < usernames.size(); i++) {
            String username = usernames.get(i);
            String yearOfStudies = yearOfStudiesList.get(i);
            Semester semester = semesters.get(i);
            String subject = subjects.get(i);
            TypeOfClass typeOfClass = typeOfClasses.get(i);
            int numberOfClasses = numberOfClassesList.get(i);
            int numberOfStudents = numberOfStudentsList.get(i);

            Criteria criteria = criteriaService.findById(i + 1L); // Assuming criteria ID is generated
            User user = userService.create(new User(username));

            this.noCriteriaService.create(criteria, yearOfStudies, semester, subject, typeOfClass, numberOfClasses, numberOfStudents, user);
        }

        return "redirect:/";
    }
}