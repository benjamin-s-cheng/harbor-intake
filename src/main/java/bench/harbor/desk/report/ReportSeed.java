package bench.harbor.desk.report;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ReportSeed implements CommandLineRunner {
    private final ReportService service;
    private final ReportRepository repository;

    public ReportSeed(ReportService service, ReportRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("report-harbor-01", "daily report 1", "report", "Seeded daily report 1 for harbor.", 2);
        save("report-harbor-02", "daily report 2", "report", "Seeded daily report 2 for harbor.", 3);
        save("report-harbor-03", "daily report 3", "report", "Seeded daily report 3 for harbor.", 4);
        save("report-harbor-04", "daily report 4", "report", "Seeded daily report 4 for harbor.", 5);
        save("report-harbor-05", "daily report 5", "report", "Seeded daily report 5 for harbor.", 1);
        save("report-harbor-06", "daily report 6", "report", "Seeded daily report 6 for harbor.", 2);
        save("report-harbor-07", "daily report 7", "report", "Seeded daily report 7 for harbor.", 3);
        save("report-harbor-08", "daily report 8", "report", "Seeded daily report 8 for harbor.", 4);
        save("report-harbor-09", "daily report 9", "report", "Seeded daily report 9 for harbor.", 5);
        save("report-harbor-10", "daily report 10", "report", "Seeded daily report 10 for harbor.", 1);
        save("report-harbor-11", "daily report 11", "report", "Seeded daily report 11 for harbor.", 2);
        save("report-harbor-12", "daily report 12", "report", "Seeded daily report 12 for harbor.", 3);
        save("report-harbor-13", "daily report 13", "report", "Seeded daily report 13 for harbor.", 4);
        save("report-harbor-14", "daily report 14", "report", "Seeded daily report 14 for harbor.", 5);
        save("report-harbor-15", "daily report 15", "report", "Seeded daily report 15 for harbor.", 1);
        save("report-harbor-16", "daily report 16", "report", "Seeded daily report 16 for harbor.", 2);
        save("report-harbor-17", "daily report 17", "report", "Seeded daily report 17 for harbor.", 3);
        save("report-harbor-18", "daily report 18", "report", "Seeded daily report 18 for harbor.", 4);
        save("report-harbor-19", "daily report 19", "report", "Seeded daily report 19 for harbor.", 5);
        save("report-harbor-20", "daily report 20", "report", "Seeded daily report 20 for harbor.", 1);
        save("report-harbor-21", "daily report 21", "report", "Seeded daily report 21 for harbor.", 2);
        save("report-harbor-22", "daily report 22", "report", "Seeded daily report 22 for harbor.", 3);
        save("report-harbor-23", "daily report 23", "report", "Seeded daily report 23 for harbor.", 4);
        save("report-harbor-24", "daily report 24", "report", "Seeded daily report 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new ReportCommand(externalId, title, lane, detail, true, priority));
    }
}
