package mk.ukim.finki.izborzvanje.web;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.izborzvanje.model.Report;
import mk.ukim.finki.izborzvanje.model.User;
import mk.ukim.finki.izborzvanje.service.ReportService;
import mk.ukim.finki.izborzvanje.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Comparator;

@Controller
@RequestMapping("/Criteria/MyReports")
public class CreatedReportsController {

    private final UserService userService;
    private final ReportService reportService;

    public CreatedReportsController(UserService userService, ReportService reportService) {
        this.userService = userService;
        this.reportService = reportService;
    }


    @GetMapping()
    public String getPage(HttpServletRequest req, Model model, RedirectAttributes redirectAttributes) {

        String username = req.getRemoteUser();
        User user = userService.findById(username);

        Report newestReport = reportService.findByUser(user).stream()
                .filter(report -> report.getDateCreated() != null)
                .max(Comparator.comparing(Report::getDateCreated))
                .orElse(null);

        model.addAttribute("userReports", reportService.findByUser(user));
        model.addAttribute("newestReportId", newestReport != null ? newestReport.getId() : null);


        return "final-template/myreports.html";
    }

    @PostMapping("/deleteReport/{reportId}")
    public String deleteReport(@PathVariable Long reportId,
                                 RedirectAttributes redirectAttributes){

        reportService.delete(reportId);
        redirectAttributes.addFlashAttribute("deleteMessage", "Успешно избришан реферат!");
        return "redirect:/Criteria/MyReports";
    }
}
