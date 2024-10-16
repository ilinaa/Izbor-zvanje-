package mk.ukim.finki.izborzvanje.service.impl;

import mk.ukim.finki.izborzvanje.model.GeneralTerm;
import mk.ukim.finki.izborzvanje.model.GeneralTermByReport;
import mk.ukim.finki.izborzvanje.model.Report;
import mk.ukim.finki.izborzvanje.repository.GeneralTermsByReportRepository;
import mk.ukim.finki.izborzvanje.service.GeneralTermsByReportService;
import org.springframework.stereotype.Service;

@Service
public class GeneralTermsByReportServiceImpl implements GeneralTermsByReportService {
    private final GeneralTermsByReportRepository generalTermsByReportRepository;

    public GeneralTermsByReportServiceImpl(GeneralTermsByReportRepository generalTermsByReportRepository) {
        this.generalTermsByReportRepository = generalTermsByReportRepository;
    }

    @Override
    public GeneralTermByReport create(GeneralTerm term, Report report, String description, boolean meetsCondition) {
        GeneralTermByReport termByReport = new GeneralTermByReport(term,report,description, meetsCondition);
        return generalTermsByReportRepository.save(termByReport);
    }
}
