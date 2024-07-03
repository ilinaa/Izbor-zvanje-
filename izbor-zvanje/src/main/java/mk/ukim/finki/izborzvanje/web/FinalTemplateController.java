package mk.ukim.finki.izborzvanje.web;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.izborzvanje.model.NOCriteriaDto;
import mk.ukim.finki.izborzvanje.model.SPCriteria;
import mk.ukim.finki.izborzvanje.model.SpCriteriaDto;
import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.service.NOCriteriaService;
import mk.ukim.finki.izborzvanje.service.SPCriteriaService;
import mk.ukim.finki.izborzvanje.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/FinalTemplate")
public class FinalTemplateController {
    private final SPCriteriaService spCriteriaService;
    private final NOCriteriaService noCriteriaService;
    private final UserService userService;

    public FinalTemplateController(SPCriteriaService spCriteriaService, NOCriteriaService noCriteriaService, UserService userService) {
        this.spCriteriaService = spCriteriaService;
        this.noCriteriaService = noCriteriaService;

        this.userService = userService;
    }

    @GetMapping
    public String getPage(HttpServletRequest req, Model model) {
        String username = req.getRemoteUser();
        User user = userService.findById(username);

        List<NOCriteriaDto> noCriteriaListCycleOfStudies = noCriteriaService.calculateCriteriaPointsByUser(username); //.reversed();

        List<SpCriteriaDto> spCriteriaListFalse = spCriteriaService.calculateCriteriaPointsByUser(username)
                .stream().filter(s -> !s.activitiesOfWiderInterest).toList();

        List<SpCriteriaDto> spCriteriaListTrue = spCriteriaService.calculateCriteriaPointsByUser(username)
                .stream().filter(s -> s.activitiesOfWiderInterest).toList();

        model.addAttribute("noCriteriaListCycleOfStudies", noCriteriaListCycleOfStudies);
        model.addAttribute("spCriteriaListFalse", spCriteriaListFalse);
        model.addAttribute("spCriteriaListTrue", spCriteriaListTrue);

        return "final-template/index";
    }
}
