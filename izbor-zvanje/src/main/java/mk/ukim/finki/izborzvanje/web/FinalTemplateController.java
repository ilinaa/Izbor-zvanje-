package mk.ukim.finki.izborzvanje.web;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.izborzvanje.model.SPCriteria;
import mk.ukim.finki.izborzvanje.model.SpCriteriaDto;
import mk.ukim.finki.izborzvanje.model.User;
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
    private final UserService userService;

    public FinalTemplateController(SPCriteriaService spCriteriaService, UserService userService) {
        this.spCriteriaService = spCriteriaService;
        this.userService = userService;
    }

    @GetMapping
    public String getPage(HttpServletRequest req, Model model) {
        String username = req.getRemoteUser();
        User user = userService.findById(username);

        List<SpCriteriaDto> spCriteriaListByUserId = spCriteriaService.calculateCriteriaPointsByUser(username);

        System.out.println(spCriteriaListByUserId.toString());

        model.addAttribute("spCriteriaList", spCriteriaListByUserId);
        return "final-template/index";
    }
}
