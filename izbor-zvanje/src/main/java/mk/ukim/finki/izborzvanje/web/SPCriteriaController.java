package mk.ukim.finki.izborzvanje.web;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.izborzvanje.model.Criteria;
import mk.ukim.finki.izborzvanje.repository.CriteriaRepository;
import mk.ukim.finki.izborzvanje.service.CriteriaService;
import mk.ukim.finki.izborzvanje.service.SPCriteriaService;
import mk.ukim.finki.izborzvanje.service.UserService;
import mk.ukim.finki.izborzvanje.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/Criteria/SP")
public class SPCriteriaController {
    private final SPCriteriaService spCriteriaService;
    private final CriteriaRepository criteriaRepository;
    private final CriteriaService criteriaService;
    private final UserService userService;

    public SPCriteriaController(SPCriteriaService spCriteriaService, CriteriaService criteriaService, CriteriaRepository criteriaRepository, UserService userService) {
        this.spCriteriaService = spCriteriaService;
        this.criteriaRepository = criteriaRepository;
        this.criteriaService = criteriaService;
        this.userService = userService;
    }

    @GetMapping
    public String getSPCriteriaPage(@RequestParam(required = false) Long criteriaId, Model model){



        List<Criteria> criteriaList = criteriaService.listAllSPCriteria();

        model.addAttribute("criteriaList", criteriaList);
        model.addAttribute("field", "SP");
        if(criteriaId!= null) {
            model.addAttribute("criteria", this.criteriaService.findById(criteriaId));
            model.addAttribute("criteriaDetails", "2.html");
            model.addAttribute("showDetails", true);
        }

        return "criteria";
    }

    @PostMapping("/{id}")
    public String addCriteria(HttpServletRequest req,
                              @PathVariable Long id,
                              String name,
                              int points, int year){
        Criteria criteria = this.criteriaService.findById(id);
        String username = req.getRemoteUser();
        User user = userService.findById(username);
        //Criteria criteria, User user, String name, int points,int year
        spCriteriaService.create(criteria,user, name,points, year);
        return "redirect:/Criteria/SP";
    }

}
