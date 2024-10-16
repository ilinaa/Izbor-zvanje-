package mk.ukim.finki.izborzvanje.service;

import mk.ukim.finki.izborzvanje.model.GeneralTerm;
import mk.ukim.finki.izborzvanje.model.GeneralTermByReport;
import mk.ukim.finki.izborzvanje.model.Report;
import mk.ukim.finki.izborzvanje.repository.GeneralTermsByReportRepository;

public interface GeneralTermsByReportService {
    public GeneralTermByReport create(GeneralTerm term, Report report, String description, boolean meetsCondition);
}
