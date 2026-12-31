package services;

import repositories.IReportRepository;

public class ReportService implements IReportService {
    private final IReportRepository reportRepository;

    public ReportService(IReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }
}
