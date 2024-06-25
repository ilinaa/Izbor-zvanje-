package mk.ukim.finki.izborzvanje.web;

import mk.ukim.finki.izborzvanje.model.Enumerations.Field;
import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.repository.CriteriaRepository;
import mk.ukim.finki.izborzvanje.service.SPCriteriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/sp-criteria")
public class SPCriteriaController {
    private final SPCriteriaService spCriteriaService;
    private final CriteriaRepository criteriaRepository;

    public SPCriteriaController(SPCriteriaService spCriteriaService, CriteriaRepository criteriaRepository) {
        this.spCriteriaService = spCriteriaService;
        this.criteriaRepository = criteriaRepository;
    }

    @GetMapping
    public String getSPCriteriaPage(Model model){

       /* model.addAttribute("spCriteria", spCriteriaService.findByCriteriaIdAndUser());*/
        model.addAttribute("criteriaDetails", "2.html");
        return "criteria";
    }



}
