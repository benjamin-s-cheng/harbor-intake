package bench.harbor.desk.outage;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class OutageSeed implements CommandLineRunner {
    private final OutageService service;
    private final OutageRepository repository;

    public OutageSeed(OutageService service, OutageRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("outage-harbor-01", "outage note 1", "outage", "Seeded outage note 1 for harbor.", 2);
        save("outage-harbor-02", "outage note 2", "outage", "Seeded outage note 2 for harbor.", 3);
        save("outage-harbor-03", "outage note 3", "outage", "Seeded outage note 3 for harbor.", 4);
        save("outage-harbor-04", "outage note 4", "outage", "Seeded outage note 4 for harbor.", 5);
        save("outage-harbor-05", "outage note 5", "outage", "Seeded outage note 5 for harbor.", 1);
        save("outage-harbor-06", "outage note 6", "outage", "Seeded outage note 6 for harbor.", 2);
        save("outage-harbor-07", "outage note 7", "outage", "Seeded outage note 7 for harbor.", 3);
        save("outage-harbor-08", "outage note 8", "outage", "Seeded outage note 8 for harbor.", 4);
        save("outage-harbor-09", "outage note 9", "outage", "Seeded outage note 9 for harbor.", 5);
        save("outage-harbor-10", "outage note 10", "outage", "Seeded outage note 10 for harbor.", 1);
        save("outage-harbor-11", "outage note 11", "outage", "Seeded outage note 11 for harbor.", 2);
        save("outage-harbor-12", "outage note 12", "outage", "Seeded outage note 12 for harbor.", 3);
        save("outage-harbor-13", "outage note 13", "outage", "Seeded outage note 13 for harbor.", 4);
        save("outage-harbor-14", "outage note 14", "outage", "Seeded outage note 14 for harbor.", 5);
        save("outage-harbor-15", "outage note 15", "outage", "Seeded outage note 15 for harbor.", 1);
        save("outage-harbor-16", "outage note 16", "outage", "Seeded outage note 16 for harbor.", 2);
        save("outage-harbor-17", "outage note 17", "outage", "Seeded outage note 17 for harbor.", 3);
        save("outage-harbor-18", "outage note 18", "outage", "Seeded outage note 18 for harbor.", 4);
        save("outage-harbor-19", "outage note 19", "outage", "Seeded outage note 19 for harbor.", 5);
        save("outage-harbor-20", "outage note 20", "outage", "Seeded outage note 20 for harbor.", 1);
        save("outage-harbor-21", "outage note 21", "outage", "Seeded outage note 21 for harbor.", 2);
        save("outage-harbor-22", "outage note 22", "outage", "Seeded outage note 22 for harbor.", 3);
        save("outage-harbor-23", "outage note 23", "outage", "Seeded outage note 23 for harbor.", 4);
        save("outage-harbor-24", "outage note 24", "outage", "Seeded outage note 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new OutageCommand(externalId, title, lane, detail, true, priority));
    }
}
