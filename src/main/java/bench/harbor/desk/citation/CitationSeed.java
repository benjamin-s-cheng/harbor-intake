package bench.harbor.desk.citation;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CitationSeed implements CommandLineRunner {
    private final CitationService service;
    private final CitationRepository repository;

    public CitationSeed(CitationService service, CitationRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("citation-harbor-01", "source citation 1", "citation", "Seeded source citation 1 for harbor.", 2);
        save("citation-harbor-02", "source citation 2", "citation", "Seeded source citation 2 for harbor.", 3);
        save("citation-harbor-03", "source citation 3", "citation", "Seeded source citation 3 for harbor.", 4);
        save("citation-harbor-04", "source citation 4", "citation", "Seeded source citation 4 for harbor.", 5);
        save("citation-harbor-05", "source citation 5", "citation", "Seeded source citation 5 for harbor.", 1);
        save("citation-harbor-06", "source citation 6", "citation", "Seeded source citation 6 for harbor.", 2);
        save("citation-harbor-07", "source citation 7", "citation", "Seeded source citation 7 for harbor.", 3);
        save("citation-harbor-08", "source citation 8", "citation", "Seeded source citation 8 for harbor.", 4);
        save("citation-harbor-09", "source citation 9", "citation", "Seeded source citation 9 for harbor.", 5);
        save("citation-harbor-10", "source citation 10", "citation", "Seeded source citation 10 for harbor.", 1);
        save("citation-harbor-11", "source citation 11", "citation", "Seeded source citation 11 for harbor.", 2);
        save("citation-harbor-12", "source citation 12", "citation", "Seeded source citation 12 for harbor.", 3);
        save("citation-harbor-13", "source citation 13", "citation", "Seeded source citation 13 for harbor.", 4);
        save("citation-harbor-14", "source citation 14", "citation", "Seeded source citation 14 for harbor.", 5);
        save("citation-harbor-15", "source citation 15", "citation", "Seeded source citation 15 for harbor.", 1);
        save("citation-harbor-16", "source citation 16", "citation", "Seeded source citation 16 for harbor.", 2);
        save("citation-harbor-17", "source citation 17", "citation", "Seeded source citation 17 for harbor.", 3);
        save("citation-harbor-18", "source citation 18", "citation", "Seeded source citation 18 for harbor.", 4);
        save("citation-harbor-19", "source citation 19", "citation", "Seeded source citation 19 for harbor.", 5);
        save("citation-harbor-20", "source citation 20", "citation", "Seeded source citation 20 for harbor.", 1);
        save("citation-harbor-21", "source citation 21", "citation", "Seeded source citation 21 for harbor.", 2);
        save("citation-harbor-22", "source citation 22", "citation", "Seeded source citation 22 for harbor.", 3);
        save("citation-harbor-23", "source citation 23", "citation", "Seeded source citation 23 for harbor.", 4);
        save("citation-harbor-24", "source citation 24", "citation", "Seeded source citation 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new CitationCommand(externalId, title, lane, detail, true, priority));
    }
}
