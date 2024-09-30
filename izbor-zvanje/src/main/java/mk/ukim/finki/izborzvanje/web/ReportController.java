package mk.ukim.finki.izborzvanje.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/Referat")
public class ReportController {

    @GetMapping()
    public String getPage() {
        return "final-template/report.html";
    }

    @PostMapping("/submit")
    public String submitData(@RequestParam String biography,
                             @RequestParam String teaching,
                             @RequestParam String research,
                             @RequestParam String paper,
                             @RequestParam String confPaper,
                             @RequestParam String professionalWork){

        return "";
    }
}
