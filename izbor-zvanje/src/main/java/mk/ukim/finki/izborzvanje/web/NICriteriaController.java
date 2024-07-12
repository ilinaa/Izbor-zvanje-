//package mk.ukim.finki.izborzvanje.web;
//
//import jakarta.servlet.http.HttpServletRequest;
//import mk.ukim.finki.izborzvanje.model.Criteria;
//import mk.ukim.finki.izborzvanje.model.NICriteria.Mentoring;
//import mk.ukim.finki.izborzvanje.model.NICriteria.Projects;
//import mk.ukim.finki.izborzvanje.model.NICriteria.Publications;
//import mk.ukim.finki.izborzvanje.model.Student;
//import mk.ukim.finki.izborzvanje.model.User;
//import mk.ukim.finki.izborzvanje.service.CriteriaService;
//import mk.ukim.finki.izborzvanje.service.NI.MentoringService;
//import mk.ukim.finki.izborzvanje.service.NI.ProjectsService;
//import mk.ukim.finki.izborzvanje.service.NI.PublicationsService;
//import mk.ukim.finki.izborzvanje.service.StudentService;
//import mk.ukim.finki.izborzvanje.service.UserService;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.servlet.mvc.support.RedirectAttributes;
//
//import java.util.List;
//
//@Controller
//@RequestMapping("/Criteria/NI")
//public class NICriteriaController {
//    private final CriteriaService criteriaService;
//    private final UserService userService;
//    private final NICriteriaService niCriteriaService;
//    private final MentoringService mentoringService;
//    private final PublicationsService publicationsService;
//    private final ProjectsService projectsService;
//
//    private final StudentService studentService;
//
//    public NICriteriaController(CriteriaService criteriaService, UserService userService, NICriteriaService niCriteriaService,
//                                MentoringService mentoringService, PublicationsService publicationsService,
//                                ProjectsService projectsService, StudentService studentService) {
//        this.criteriaService = criteriaService;
//        this.userService = userService;
//        this.niCriteriaService = niCriteriaService;
//        this.mentoringService = mentoringService;
//        this.publicationsService = publicationsService;
//        this.projectsService = projectsService;
//        this.studentService = studentService;
//    }
//
//    @GetMapping()
//    public String showNICriteria(HttpServletRequest req, @RequestParam(required = false) Long criteriaId, Model model) {
//        List<Criteria> criteriaList = criteriaService.listAllNICriteria();
//        model.addAttribute("criteriaList", criteriaList);
//        model.addAttribute("field", "NI");
//        model.addAttribute("specifics", "/ni-criteria/ni-specifics.html");
//        if (criteriaId != null) {
//            model.addAttribute("criteria", this.criteriaService.findById(criteriaId));
//            model.addAttribute("showDetails", true);
//
//        }
//
//        if(criteriaId != null) {
//            if (criteriaId >= 31 || criteriaId <=34) {
//                String username = req.getRemoteUser();
//                User user = userService.findById(username);
//                Long niId = niCriteriaService.findByCriteriaAndUser(criteriaId,user).getId();
//                if (mentoringService.findByCriteriaId(niId) != null) {
//                    List<Mentoring> mentoring = mentoringService.findByCriteriaId(niId);
//                    if (mentoring != null) {
//                        model.addAttribute("mentoring", mentoring);
//                    }
//
//                    model.addAttribute("criteriaDetails", "/ni-criteria/mentoring.html");
//                }
//            }
//
//            if (criteriaId >= 40 || criteriaId <= 69 ) {
//                String username = req.getRemoteUser();
//                User user = userService.findById(username);
//                Long niId = niCriteriaService.findByCriteriaAndUser(criteriaId,user).getId();
//                if (publicationsService.findByCriteriaId(niId) != null) {
//                    List<Publications> publications = publicationsService.findByCriteriaId(niId);
//                    if (publications != null) {
//                        model.addAttribute("publications", publications);
//                    }
//
//                    model.addAttribute("criteriaDetails", "/ni-criteria/publications.html");
//                }
//            }
//
//            if (criteriaId >= 35|| criteriaId <= 39 ) {
//                String username = req.getRemoteUser();
//                User user = userService.findById(username);
//                Long niId = niCriteriaService.findByCriteriaAndUser(criteriaId,user).getId();
//                if (projectsService.findByCriteriaId(niId) != null) {
//                    List<Projects> projects = projectsService.findByCriteriaId(niId);
//                    if (projects != null) {
//                        model.addAttribute("projects", projects);
//                    }
//
//                    model.addAttribute("criteriaDetails", "/ni-criteria/projects.html");
//                }
//            }
//
//
//            System.out.println("Returning criteria page");
//        }
//        return "criteria";
//    }
//    @PostMapping("/mentoring/{criteriaId}")
//    public String addMentoring(HttpServletRequest req,
//                               @PathVariable Long criteriaId,
//                               @RequestParam String index,
//                               @RequestParam String name,
//                               @RequestParam String lastName,
//                               @RequestParam String title) {
//
//
//        // Retrieve the logged-in user
//        String username = req.getRemoteUser();
//        User user = userService.findById(username);
//
//        // Find or create the corresponding NI Criteria object
//
//        NICriteria niCriteria = niCriteriaService.findByCriteriaAndUser(criteriaId, user);
//        if (niCriteria == null) {
//            // Handle case where NI Criteria is not found
//            // You may want to redirect to an error page or handle it based on your application logic
//            return "redirect:/error";
//        }
//
//        // Create a new Mentoring object
//        Student student = new Student(index, name, lastName);
//        studentService.save(student);
//        Mentoring mentoring = new Mentoring(student, niCriteria, title);
//
//        // Save the Mentoring object
//        mentoringService.save(mentoring);
//
//        // Redirect back to the mentoring details page with updated data
//        return "redirect:/Criteria/NI?criteriaId=" + criteriaId;
//    }
//
//
//    @PostMapping("/edit/mentoring/{criteriaId}/{niCriteriaId}")
//    public String editMentoring(@PathVariable Long criteriaId,
//                                @PathVariable Long niCriteriaId,
//                                @RequestParam String name,
//                                @RequestParam String lastName,
//                                @RequestParam String title,
//                                RedirectAttributes redirectAttributes) {
//
//        Mentoring mentoring = mentoringService.findById(niCriteriaId);
//        if (mentoring == null) {
//            return "redirect:/error";
//        }
//
//        Student student = mentoring.getStudent();
//        student.setName(name);
//        student.setLastName(lastName);
//        mentoring.setTitle(title);
//
//        studentService.save(student);
//        mentoringService.save(mentoring);
//
//        redirectAttributes.addFlashAttribute("message", "Mentoring details successfully saved!");
//
//        return "redirect:/Criteria/NI?criteriaId=" + criteriaId;
//    }
//
//    @PostMapping("/delete/mentoring/{criteriaId}/{noCriteriaId}")
//    public String deleteMentoring(@PathVariable Long criteriaId,
//                                 @PathVariable Long noCriteriaId){
//
//        mentoringService.delete(noCriteriaId);
//        return "redirect:/Criteria/NO?criteriaId=" + criteriaId;
//    }
//
//    @PostMapping("/publications/{criteriaId}")
//    public String addPublications(HttpServletRequest req,
//                               @PathVariable Long criteriaId,
//                               @RequestParam String authors,
//                               @RequestParam String Title,
//                               @RequestParam Integer year,
//                               @RequestParam String locationName,
//                               @RequestParam Integer NoOfAuthors) {
//
//
//        // Retrieve the logged-in user
//        String username = req.getRemoteUser();
//        User user = userService.findById(username);
//
//        // Find or create the corresponding NI Criteria object
//
//        NICriteria niCriteria = niCriteriaService.findByCriteriaAndUser(criteriaId, user);
//        if (niCriteria == null) {
//            // Handle case where NI Criteria is not found
//            // You may want to redirect to an error page or handle it based on your application logic
//            return "redirect:/error";
//        }
//
//        // Create a new Mentoring object
//        Publications publications = new Publications(authors, Title, year, locationName, NoOfAuthors, niCriteria);
//        // Save the Mentoring object
//        publicationsService.savePublications(publications);
//
//        // Redirect back to the mentoring details page with updated data
//        return "redirect:/Criteria/NI?criteriaId=" + criteriaId;
//    }
//
//
//    @PostMapping("/edit/publications/{criteriaId}/{niCriteriaId}")
//    public String editPublications(@PathVariable Long criteriaId,
//                                   @PathVariable Long niCriteriaId,
//                                   @RequestParam String authors,
//                                   @RequestParam String Title,
//                                   @RequestParam Integer year,
//                                   @RequestParam String locationName,
//                                   @RequestParam Integer NoOfAuthors,
//                                   RedirectAttributes redirectAttributes) {
//
//        Publications publications = publicationsService.findById(niCriteriaId);
//        if (publications == null) {
//            return "redirect:/error";
//        }
//
//        publications.setAuthors(authors);
//        publications.setTitle(Title);
//        publications.setYear(year);
//        publications.setLocationName(locationName);
//        publications.setNoOfAuthors(NoOfAuthors);
//
//        publicationsService.savePublications(publications);
//
//
//        redirectAttributes.addFlashAttribute("message", "Mentoring details successfully saved!");
//
//        return "redirect:/Criteria/NI?criteriaId=" + criteriaId;
//    }
//    @PostMapping("/projects/{criteriaId}")
//    public String addProjects(HttpServletRequest req,
//                               @PathVariable Long criteriaId,
//                               @RequestParam String Title,
//                               @RequestParam String fundedBy,
//                               @RequestParam Integer yearStart,
//                               @RequestParam Integer yearEnd) {
//
//
//        // Retrieve the logged-in user
//        String username = req.getRemoteUser();
//        User user = userService.findById(username);
//
//        // Find or create the corresponding NI Criteria object
//
//        NICriteria niCriteria = niCriteriaService.findByCriteriaAndUser(criteriaId, user);
//        if (niCriteria == null) {
//            // Handle case where NI Criteria is not found
//            // You may want to redirect to an error page or handle it based on your application logic
//            return "redirect:/error";
//        }
//
//        // Create a new Mentoring object
//
//        Projects projects = new Projects(Title,fundedBy,niCriteria,yearStart,yearEnd);
//
//        // Save the Mentoring object
//        projectsService.saveProject(projects);
//
//        // Redirect back to the mentoring details page with updated data
//        return "redirect:/Criteria/NI?criteriaId=" + criteriaId;
//    }
//
//
//    @PostMapping("/edit/projects/{criteriaId}/{niCriteriaId}")
//    public String editProjects(@PathVariable Long criteriaId,
//                                @PathVariable Long niCriteriaId,
//                               @RequestParam String Title,
//                               @RequestParam String fundedBy,
//                               @RequestParam Integer yearStart,
//                               @RequestParam Integer yearEnd,
//                                RedirectAttributes redirectAttributes) {
//
//        Projects projects = projectsService.findById(niCriteriaId);
//        if (projects == null) {
//            return "redirect:/error";
//        }
//
//
//        projects.setTitle(Title);
//        projects.setFundedBy(fundedBy);
//        projects.setYearStart(yearStart);
//        projects.setYearEnd(yearEnd);
//
//
//        projectsService.saveProject(projects);
//
//        redirectAttributes.addFlashAttribute("message", "Mentoring details successfully saved!");
//
//        return "redirect:/Criteria/NI?criteriaId=" + criteriaId;
//    }
//    @PostMapping("/delete/projects/{criteriaId}/{noCriteriaId}")
//    public String deleteProjects(@PathVariable Long criteriaId,
//                                  @PathVariable Long noCriteriaId){
//
//        projectsService.delete(noCriteriaId);
//
//        return "redirect:/Criteria/NO?criteriaId=" + criteriaId;
//    }
//
//}
