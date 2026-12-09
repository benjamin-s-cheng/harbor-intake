package bench.harbor.desk.handoff;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class HandoffSeed implements CommandLineRunner {
    private final HandoffService service;
    private final HandoffRepository repository;

    public HandoffSeed(HandoffService service, HandoffRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("handoff-harbor-01", "specialist handoff 1", "handoff", "Seeded specialist handoff 1 for harbor.", 2);
        save("handoff-harbor-02", "specialist handoff 2", "handoff", "Seeded specialist handoff 2 for harbor.", 3);
        save("handoff-harbor-03", "specialist handoff 3", "handoff", "Seeded specialist handoff 3 for harbor.", 4);
        save("handoff-harbor-04", "specialist handoff 4", "handoff", "Seeded specialist handoff 4 for harbor.", 5);
        save("handoff-harbor-05", "specialist handoff 5", "handoff", "Seeded specialist handoff 5 for harbor.", 1);
        save("handoff-harbor-06", "specialist handoff 6", "handoff", "Seeded specialist handoff 6 for harbor.", 2);
        save("handoff-harbor-07", "specialist handoff 7", "handoff", "Seeded specialist handoff 7 for harbor.", 3);
        save("handoff-harbor-08", "specialist handoff 8", "handoff", "Seeded specialist handoff 8 for harbor.", 4);
        save("handoff-harbor-09", "specialist handoff 9", "handoff", "Seeded specialist handoff 9 for harbor.", 5);
        save("handoff-harbor-10", "specialist handoff 10", "handoff", "Seeded specialist handoff 10 for harbor.", 1);
        save("handoff-harbor-11", "specialist handoff 11", "handoff", "Seeded specialist handoff 11 for harbor.", 2);
        save("handoff-harbor-12", "specialist handoff 12", "handoff", "Seeded specialist handoff 12 for harbor.", 3);
        save("handoff-harbor-13", "specialist handoff 13", "handoff", "Seeded specialist handoff 13 for harbor.", 4);
        save("handoff-harbor-14", "specialist handoff 14", "handoff", "Seeded specialist handoff 14 for harbor.", 5);
        save("handoff-harbor-15", "specialist handoff 15", "handoff", "Seeded specialist handoff 15 for harbor.", 1);
        save("handoff-harbor-16", "specialist handoff 16", "handoff", "Seeded specialist handoff 16 for harbor.", 2);
        save("handoff-harbor-17", "specialist handoff 17", "handoff", "Seeded specialist handoff 17 for harbor.", 3);
        save("handoff-harbor-18", "specialist handoff 18", "handoff", "Seeded specialist handoff 18 for harbor.", 4);
        save("handoff-harbor-19", "specialist handoff 19", "handoff", "Seeded specialist handoff 19 for harbor.", 5);
        save("handoff-harbor-20", "specialist handoff 20", "handoff", "Seeded specialist handoff 20 for harbor.", 1);
        save("handoff-harbor-21", "specialist handoff 21", "handoff", "Seeded specialist handoff 21 for harbor.", 2);
        save("handoff-harbor-22", "specialist handoff 22", "handoff", "Seeded specialist handoff 22 for harbor.", 3);
        save("handoff-harbor-23", "specialist handoff 23", "handoff", "Seeded specialist handoff 23 for harbor.", 4);
        save("handoff-harbor-24", "specialist handoff 24", "handoff", "Seeded specialist handoff 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new HandoffCommand(externalId, title, lane, detail, true, priority));
    }
}
