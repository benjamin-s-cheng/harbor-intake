package bench.harbor.desk.draft;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DraftSeed implements CommandLineRunner {
    private final DraftService service;
    private final DraftRepository repository;

    public DraftSeed(DraftService service, DraftRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("draft-harbor-01", "reply draft 1", "draft", "Seeded reply draft 1 for harbor.", 2);
        save("draft-harbor-02", "reply draft 2", "draft", "Seeded reply draft 2 for harbor.", 3);
        save("draft-harbor-03", "reply draft 3", "draft", "Seeded reply draft 3 for harbor.", 4);
        save("draft-harbor-04", "reply draft 4", "draft", "Seeded reply draft 4 for harbor.", 5);
        save("draft-harbor-05", "reply draft 5", "draft", "Seeded reply draft 5 for harbor.", 1);
        save("draft-harbor-06", "reply draft 6", "draft", "Seeded reply draft 6 for harbor.", 2);
        save("draft-harbor-07", "reply draft 7", "draft", "Seeded reply draft 7 for harbor.", 3);
        save("draft-harbor-08", "reply draft 8", "draft", "Seeded reply draft 8 for harbor.", 4);
        save("draft-harbor-09", "reply draft 9", "draft", "Seeded reply draft 9 for harbor.", 5);
        save("draft-harbor-10", "reply draft 10", "draft", "Seeded reply draft 10 for harbor.", 1);
        save("draft-harbor-11", "reply draft 11", "draft", "Seeded reply draft 11 for harbor.", 2);
        save("draft-harbor-12", "reply draft 12", "draft", "Seeded reply draft 12 for harbor.", 3);
        save("draft-harbor-13", "reply draft 13", "draft", "Seeded reply draft 13 for harbor.", 4);
        save("draft-harbor-14", "reply draft 14", "draft", "Seeded reply draft 14 for harbor.", 5);
        save("draft-harbor-15", "reply draft 15", "draft", "Seeded reply draft 15 for harbor.", 1);
        save("draft-harbor-16", "reply draft 16", "draft", "Seeded reply draft 16 for harbor.", 2);
        save("draft-harbor-17", "reply draft 17", "draft", "Seeded reply draft 17 for harbor.", 3);
        save("draft-harbor-18", "reply draft 18", "draft", "Seeded reply draft 18 for harbor.", 4);
        save("draft-harbor-19", "reply draft 19", "draft", "Seeded reply draft 19 for harbor.", 5);
        save("draft-harbor-20", "reply draft 20", "draft", "Seeded reply draft 20 for harbor.", 1);
        save("draft-harbor-21", "reply draft 21", "draft", "Seeded reply draft 21 for harbor.", 2);
        save("draft-harbor-22", "reply draft 22", "draft", "Seeded reply draft 22 for harbor.", 3);
        save("draft-harbor-23", "reply draft 23", "draft", "Seeded reply draft 23 for harbor.", 4);
        save("draft-harbor-24", "reply draft 24", "draft", "Seeded reply draft 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new DraftCommand(externalId, title, lane, detail, true, priority));
    }
}
