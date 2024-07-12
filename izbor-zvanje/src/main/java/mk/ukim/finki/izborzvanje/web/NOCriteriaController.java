package mk.ukim.finki.izborzvanje.web;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.izborzvanje.model.*;
import mk.ukim.finki.izborzvanje.model.Enumerations.Semester;
import mk.ukim.finki.izborzvanje.model.Enumerations.TypeOfClass;
import mk.ukim.finki.izborzvanje.service.CriteriaService;
import mk.ukim.finki.izborzvanje.service.NOCriteriaService;
import mk.ukim.finki.izborzvanje.service.SubjectService;
import mk.ukim.finki.izborzvanje.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/Criteria/NO")
public class NOCriteriaController {

    private final CriteriaService criteriaService;
    private final NOCriteriaService noCriteriaService;
    private final UserService userService;
    private final SubjectService subjectService;

    public NOCriteriaController(CriteriaService criteriaService, NOCriteriaService noCriteriaService, UserService userService, SubjectService subjectService) {
        this.criteriaService = criteriaService;
        this.noCriteriaService = noCriteriaService;
        this.userService = userService;
        this.subjectService = subjectService;
    }

    @GetMapping()
    public String showNOCriteria(HttpServletRequest req,
                                 @RequestParam(required = false) Long criteriaId,
                                 @RequestParam(required = false) Long noCriteriaId,
                                 Model model) {
        List<Criteria> criteriaList = criteriaService.listAllNOCriteria();
        List<Criteria> memberCriteriaList = null;
        List<Criteria> teachingCriteriaList = null;
        List<Criteria> workCriteriaList = null;
        List<Subject> subjectList = subjectService.getAllSubjects();

        // Limit the criteria list to the first three elements
        if (criteriaList.size() > 3) {
            teachingCriteriaList = criteriaList.subList(0, 3);
            memberCriteriaList = criteriaList.subList(9,15);
            workCriteriaList = criteriaList.subList(15,29);
        }

        if (criteriaId != null) {
            model.addAttribute("criteria", this.criteriaService.findById(criteriaId));
            model.addAttribute("typeOfClassOptions", TypeOfClass.values());
            model.addAttribute("criteriaDetails", "/no-criteria/1.html");
            model.addAttribute("showDetails", true);
            model.addAttribute("subjects", subjectList);

            String username = req.getRemoteUser();
            User user = userService.findById(username);
            /*String authToken = req.getHeader("Authorization");
            String cookieToken = req.getHeader("Cookie");*/

            List<NOCriteria> noCriteriaList = noCriteriaService.findByCriteriaIdAndUser(criteriaId, user);

            if (!noCriteriaList.isEmpty()) {
                model.addAttribute("noShow", "true");
                model.addAttribute("noCriteriaList", noCriteriaList);
              /*  model.addAttribute("authToken", authToken);
                model.addAttribute("cookieToken", cookieToken);*/
            }
        } else {
            model.addAttribute("showDetails", false);
        }
        model.addAttribute("noCriteriaId", noCriteriaId);
        model.addAttribute("criteriaList", teachingCriteriaList);
        model.addAttribute("field", "NO");
        model.addAttribute("memberCriteriaList", memberCriteriaList);
        model.addAttribute("workCriteriaList", workCriteriaList);
        model.addAttribute("specifics", "/no-criteria/no-specifics.html");

        return "criteria";
    }

    @PostMapping("/{criteriaId}")
    public String addCriteria(HttpServletRequest req,
                              @PathVariable Long criteriaId,
                              @RequestParam String yearOfStudies,
                              @RequestParam String subjectId,
                              @RequestParam TypeOfClass typeOfClass,
                              @RequestParam Integer numberOfClasses,
                              @RequestParam Integer numberOfStudents){
        Criteria criteria = this.criteriaService.findById(criteriaId);
        String username = req.getRemoteUser();
        User user = userService.findById(username);

        Subject subject = subjectService.getSubjectById(subjectId);
        String subjectName = subject.getName();
        String semester = subject.getSemester().toString();

        //Criteria criteria, User user, String name, int points,int year
        noCriteriaService.create(criteria, user, yearOfStudies, subjectName, semester, typeOfClass, numberOfClasses, numberOfStudents);
        return "redirect:/Criteria/NO?criteriaId=" + criteriaId;
    }

    @PostMapping("/{criteriaId}/{noCriteriaId}")
    public String editCriteria(@PathVariable Long criteriaId,
                               @PathVariable Long noCriteriaId,
                               @RequestParam String yearOfStudies,
                               @RequestParam String subjectId,
                               @RequestParam TypeOfClass typeOfClass,
                               @RequestParam Integer numberOfClasses,
                               @RequestParam Integer numberOfStudents){
        noCriteriaService.edit(noCriteriaId, yearOfStudies, subjectId, typeOfClass, numberOfClasses, numberOfStudents);
        return "redirect:/Criteria/NO?criteriaId=" + criteriaId;
    }

    @PostMapping("/delete/{criteriaId}/{noCriteriaId}")
    public String deleteCriteria(@PathVariable Long criteriaId,
                                 @PathVariable Long noCriteriaId){

        noCriteriaService.delete(noCriteriaId);
        return "redirect:/Criteria/NO?criteriaId=" + criteriaId;
    }
    @PostMapping("/deleteItem/{criteriaId}/{noCriteriaId}")
    public String deleteItemCriteria(@PathVariable Long criteriaId,
            @PathVariable Long noCriteriaId){

        noCriteriaService.delete(noCriteriaId);
        return "redirect:/Criteria/NO/items";
    }

    @PostMapping("/membership")
    public String addCriteriaMembership(HttpServletRequest req,
                               @RequestParam Long criteriaId,
                               @RequestParam Integer numberOfStudentsForMentorship){
        Criteria criteria = this.criteriaService.findById(criteriaId);
        String username = req.getRemoteUser();
        User user = userService.findById(username);
        noCriteriaService.createMentorshipNOCriteria(criteria, user, numberOfStudentsForMentorship);
        return "redirect:/Criteria/NO?criteriaId=" + criteriaId;
    }
    @PostMapping("/work")
    public String addCriteriaWork(HttpServletRequest req,
                                        @RequestParam Long criteriaId,
                                        @RequestParam String titleOfWork){
        Criteria criteria = this.criteriaService.findById(criteriaId);
        String username = req.getRemoteUser();
        User user = userService.findById(username);
        noCriteriaService.createWorkNOCriteria(criteria, user, titleOfWork);
        return "redirect:/Criteria/NO?criteriaId=" + criteriaId;
    }
    @PostMapping("/teaching")
    public String saveCriteria(HttpServletRequest req,
                               @RequestParam(name = "role", required = false) String role,
                               @RequestParam(name = "type", required = false) String type,
                               RedirectAttributes redirectAttributes) {
        String username = req.getRemoteUser();
        User user = userService.findById(username);

        if ("manager".equals(role)){
            noCriteriaService.createTeachingNOCriteria(criteriaService.findById(4L),user);
        }
        else if ("participant".equals(role)){
            noCriteriaService.createTeachingNOCriteria(criteriaService.findById(5L),user);
        }
        if ("lecture".equals(type)){
            noCriteriaService.createTeachingNOCriteria(criteriaService.findById(7L),user);
        }
        else if ("exercises".equals(type)){
            noCriteriaService.createTeachingNOCriteria(criteriaService.findById(8L),user);
        }
        if (role!=null || type !=null){
            redirectAttributes.addFlashAttribute("successMessage", "Успешно внесена ставка!");
        }


        return "redirect:/Criteria/NO"; // redirect to a success page or any other page
    }

    @GetMapping("/items")
    public String showItems(HttpServletRequest req,
                            @RequestParam(required = false) Long noCriteriaId,
                            Model model){

        List<NOCriteria> mentorCriteriaList = null;
        List<NOCriteria> teachingCriteriaList = null;
        List<NOCriteria> workCriteriaList = null;
        String username = req.getRemoteUser();
        User user = userService.findById(username);
        List<NOCriteria> noCriteriaList = noCriteriaService.findByUser(user);
        if (noCriteriaId!=null){
            model.addAttribute("noCriteriaId", noCriteriaId);
        }

        List<Long> validIds = Arrays.asList(4L, 5L, 7L, 8L);
        List<Long> validMentorIds = Arrays.asList(10L, 11L, 12L, 13L, 14L, 15L);
        List<Long> validWorkTitleIds = Arrays.asList(16L, 17L, 18L, 19L, 20L, 21L, 22L, 23L, 24L, 25L, 26L, 27L, 28L, 29L, 30L);

        teachingCriteriaList = noCriteriaList.stream()
                .filter(noCriteria -> validIds.contains(noCriteria.getCriteria().getId()))
                .toList();
        model.addAttribute("teachingCriteriaList", teachingCriteriaList);
        mentorCriteriaList = noCriteriaList.stream()
                .filter(noCriteria -> validMentorIds.contains(noCriteria.getCriteria().getId()))
                .toList();
        model.addAttribute("mentorCriteriaList", mentorCriteriaList);
        workCriteriaList = noCriteriaList.stream()
                .filter(noCriteria -> validWorkTitleIds.contains(noCriteria.getCriteria().getId()))
                .toList();
        model.addAttribute("workCriteriaList", workCriteriaList);


        if (!noCriteriaList.isEmpty()) {
            model.addAttribute("noCriteriaList", noCriteriaList);
        }

        return "/no-criteria/no-items";
    }

    @PostMapping("/editItem/{criteriaId}/{noCriteriaId}")
    public String editCriteria(@PathVariable Long criteriaId,
                               @PathVariable Long noCriteriaId,
                               @RequestParam(required = false) Integer studentsForMentorship,
                               @RequestParam(required = false) String nameOfWorkTitle){

        if(nameOfWorkTitle!=null){
            noCriteriaService.edit(noCriteriaId, nameOfWorkTitle);
        }else if(studentsForMentorship != null){
            noCriteriaService.edit(noCriteriaId, studentsForMentorship);
        }
        return "redirect:/Criteria/NO/items";
    }
}