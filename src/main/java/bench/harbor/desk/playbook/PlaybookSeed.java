package bench.harbor.desk.playbook;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class PlaybookSeed implements CommandLineRunner {
    private final PlaybookService service;
    private final PlaybookRepository repository;

    public PlaybookSeed(PlaybookService service, PlaybookRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("playbook-harbor-01", "playbook step 1", "playbook", "Seeded playbook step 1 for harbor.", 2);
        save("playbook-harbor-02", "playbook step 2", "playbook", "Seeded playbook step 2 for harbor.", 3);
        save("playbook-harbor-03", "playbook step 3", "playbook", "Seeded playbook step 3 for harbor.", 4);
        save("playbook-harbor-04", "playbook step 4", "playbook", "Seeded playbook step 4 for harbor.", 5);
        save("playbook-harbor-05", "playbook step 5", "playbook", "Seeded playbook step 5 for harbor.", 1);
        save("playbook-harbor-06", "playbook step 6", "playbook", "Seeded playbook step 6 for harbor.", 2);
        save("playbook-harbor-07", "playbook step 7", "playbook", "Seeded playbook step 7 for harbor.", 3);
        save("playbook-harbor-08", "playbook step 8", "playbook", "Seeded playbook step 8 for harbor.", 4);
        save("playbook-harbor-09", "playbook step 9", "playbook", "Seeded playbook step 9 for harbor.", 5);
        save("playbook-harbor-10", "playbook step 10", "playbook", "Seeded playbook step 10 for harbor.", 1);
        save("playbook-harbor-11", "playbook step 11", "playbook", "Seeded playbook step 11 for harbor.", 2);
        save("playbook-harbor-12", "playbook step 12", "playbook", "Seeded playbook step 12 for harbor.", 3);
        save("playbook-harbor-13", "playbook step 13", "playbook", "Seeded playbook step 13 for harbor.", 4);
        save("playbook-harbor-14", "playbook step 14", "playbook", "Seeded playbook step 14 for harbor.", 5);
        save("playbook-harbor-15", "playbook step 15", "playbook", "Seeded playbook step 15 for harbor.", 1);
        save("playbook-harbor-16", "playbook step 16", "playbook", "Seeded playbook step 16 for harbor.", 2);
        save("playbook-harbor-17", "playbook step 17", "playbook", "Seeded playbook step 17 for harbor.", 3);
        save("playbook-harbor-18", "playbook step 18", "playbook", "Seeded playbook step 18 for harbor.", 4);
        save("playbook-harbor-19", "playbook step 19", "playbook", "Seeded playbook step 19 for harbor.", 5);
        save("playbook-harbor-20", "playbook step 20", "playbook", "Seeded playbook step 20 for harbor.", 1);
        save("playbook-harbor-21", "playbook step 21", "playbook", "Seeded playbook step 21 for harbor.", 2);
        save("playbook-harbor-22", "playbook step 22", "playbook", "Seeded playbook step 22 for harbor.", 3);
        save("playbook-harbor-23", "playbook step 23", "playbook", "Seeded playbook step 23 for harbor.", 4);
        save("playbook-harbor-24", "playbook step 24", "playbook", "Seeded playbook step 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new PlaybookCommand(externalId, title, lane, detail, true, priority));
    }
}
