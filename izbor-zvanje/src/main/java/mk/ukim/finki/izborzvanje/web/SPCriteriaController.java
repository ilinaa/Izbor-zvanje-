package mk.ukim.finki.izborzvanje.web;

import mk.ukim.finki.izborzvanje.service.SPCriteriaService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/sp-criteria")
public class SPCriteriaController {
    private final SPCriteriaService spCriteriaService;

    public SPCriteriaController(SPCriteriaService spCriteriaService) {
        this.spCriteriaService = spCriteriaService;
    }

    @GetMapping
    public String getSPCriteriaPage(){
        return "sp-criteria/index";
    }


}
