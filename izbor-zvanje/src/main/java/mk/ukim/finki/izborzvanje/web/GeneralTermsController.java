package mk.ukim.finki.izborzvanje.web;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.izborzvanje.model.GeneralTerm;
import mk.ukim.finki.izborzvanje.model.GeneralTermByReport;
import mk.ukim.finki.izborzvanje.service.GeneralTermService;
import mk.ukim.finki.izborzvanje.service.GeneralTermsByReportService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/Criteria/GeneralTerms")
public class GeneralTermsController {

    private final GeneralTermService generalTermService;
    private final GeneralTermsByReportService generalTermsByReportService;

    public GeneralTermsController(GeneralTermService generalTermService, GeneralTermsByReportService generalTermsByReportService) {
        this.generalTermService = generalTermService;
        this.generalTermsByReportService = generalTermsByReportService;
    }

    @GetMapping("/AssociateProfessor/{reportId}")
    public String getGeneralTermsForAssociateProfessor(HttpServletRequest req,
                                                       @PathVariable(required = true) Long reportId, Model model
                                                       ){

        model.addAttribute("terms", generalTermService.findByTypeTermAssociateProfessor());

      return "/final-template/terms-associate.html";
    }

    @PostMapping("/AssociateProfessor/{reportId}/save")
    public String saveGeneralTerms(@RequestParam List<Boolean> meetsCondition,
                                   @RequestParam List<String> description,
                                   @PathVariable Long reportId) {
        // Process the submitted data
        for (int i = 0; i < meetsCondition.size(); i++) {
            GeneralTermByReport term = new GeneralTermByReport();
            term.setMeetsCondition(meetsCondition.get(i)); // Assuming meetsCondition contains the IDs
            term.setDescription(description.get(i));
            term.setTerm(null);
            term.setReport(null);

            // Save or process the term object as needed
        }

        // Redirect or return a view
        return "redirect:/somewhere";
    }
}
