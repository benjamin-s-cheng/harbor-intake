package bench.harbor.desk.sla;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SlaSeed implements CommandLineRunner {
    private final SlaService service;
    private final SlaRepository repository;

    public SlaSeed(SlaService service, SlaRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("sla-harbor-01", "sla clock 1", "sla", "Seeded sla clock 1 for harbor.", 2);
        save("sla-harbor-02", "sla clock 2", "sla", "Seeded sla clock 2 for harbor.", 3);
        save("sla-harbor-03", "sla clock 3", "sla", "Seeded sla clock 3 for harbor.", 4);
        save("sla-harbor-04", "sla clock 4", "sla", "Seeded sla clock 4 for harbor.", 5);
        save("sla-harbor-05", "sla clock 5", "sla", "Seeded sla clock 5 for harbor.", 1);
        save("sla-harbor-06", "sla clock 6", "sla", "Seeded sla clock 6 for harbor.", 2);
        save("sla-harbor-07", "sla clock 7", "sla", "Seeded sla clock 7 for harbor.", 3);
        save("sla-harbor-08", "sla clock 8", "sla", "Seeded sla clock 8 for harbor.", 4);
        save("sla-harbor-09", "sla clock 9", "sla", "Seeded sla clock 9 for harbor.", 5);
        save("sla-harbor-10", "sla clock 10", "sla", "Seeded sla clock 10 for harbor.", 1);
        save("sla-harbor-11", "sla clock 11", "sla", "Seeded sla clock 11 for harbor.", 2);
        save("sla-harbor-12", "sla clock 12", "sla", "Seeded sla clock 12 for harbor.", 3);
        save("sla-harbor-13", "sla clock 13", "sla", "Seeded sla clock 13 for harbor.", 4);
        save("sla-harbor-14", "sla clock 14", "sla", "Seeded sla clock 14 for harbor.", 5);
        save("sla-harbor-15", "sla clock 15", "sla", "Seeded sla clock 15 for harbor.", 1);
        save("sla-harbor-16", "sla clock 16", "sla", "Seeded sla clock 16 for harbor.", 2);
        save("sla-harbor-17", "sla clock 17", "sla", "Seeded sla clock 17 for harbor.", 3);
        save("sla-harbor-18", "sla clock 18", "sla", "Seeded sla clock 18 for harbor.", 4);
        save("sla-harbor-19", "sla clock 19", "sla", "Seeded sla clock 19 for harbor.", 5);
        save("sla-harbor-20", "sla clock 20", "sla", "Seeded sla clock 20 for harbor.", 1);
        save("sla-harbor-21", "sla clock 21", "sla", "Seeded sla clock 21 for harbor.", 2);
        save("sla-harbor-22", "sla clock 22", "sla", "Seeded sla clock 22 for harbor.", 3);
        save("sla-harbor-23", "sla clock 23", "sla", "Seeded sla clock 23 for harbor.", 4);
        save("sla-harbor-24", "sla clock 24", "sla", "Seeded sla clock 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new SlaCommand(externalId, title, lane, detail, true, priority));
    }
}
