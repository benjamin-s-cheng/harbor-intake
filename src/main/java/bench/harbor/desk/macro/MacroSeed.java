package bench.harbor.desk.macro;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MacroSeed implements CommandLineRunner {
    private final MacroService service;
    private final MacroRepository repository;

    public MacroSeed(MacroService service, MacroRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("macro-harbor-01", "reply macro 1", "macro", "Seeded reply macro 1 for harbor.", 2);
        save("macro-harbor-02", "reply macro 2", "macro", "Seeded reply macro 2 for harbor.", 3);
        save("macro-harbor-03", "reply macro 3", "macro", "Seeded reply macro 3 for harbor.", 4);
        save("macro-harbor-04", "reply macro 4", "macro", "Seeded reply macro 4 for harbor.", 5);
        save("macro-harbor-05", "reply macro 5", "macro", "Seeded reply macro 5 for harbor.", 1);
        save("macro-harbor-06", "reply macro 6", "macro", "Seeded reply macro 6 for harbor.", 2);
        save("macro-harbor-07", "reply macro 7", "macro", "Seeded reply macro 7 for harbor.", 3);
        save("macro-harbor-08", "reply macro 8", "macro", "Seeded reply macro 8 for harbor.", 4);
        save("macro-harbor-09", "reply macro 9", "macro", "Seeded reply macro 9 for harbor.", 5);
        save("macro-harbor-10", "reply macro 10", "macro", "Seeded reply macro 10 for harbor.", 1);
        save("macro-harbor-11", "reply macro 11", "macro", "Seeded reply macro 11 for harbor.", 2);
        save("macro-harbor-12", "reply macro 12", "macro", "Seeded reply macro 12 for harbor.", 3);
        save("macro-harbor-13", "reply macro 13", "macro", "Seeded reply macro 13 for harbor.", 4);
        save("macro-harbor-14", "reply macro 14", "macro", "Seeded reply macro 14 for harbor.", 5);
        save("macro-harbor-15", "reply macro 15", "macro", "Seeded reply macro 15 for harbor.", 1);
        save("macro-harbor-16", "reply macro 16", "macro", "Seeded reply macro 16 for harbor.", 2);
        save("macro-harbor-17", "reply macro 17", "macro", "Seeded reply macro 17 for harbor.", 3);
        save("macro-harbor-18", "reply macro 18", "macro", "Seeded reply macro 18 for harbor.", 4);
        save("macro-harbor-19", "reply macro 19", "macro", "Seeded reply macro 19 for harbor.", 5);
        save("macro-harbor-20", "reply macro 20", "macro", "Seeded reply macro 20 for harbor.", 1);
        save("macro-harbor-21", "reply macro 21", "macro", "Seeded reply macro 21 for harbor.", 2);
        save("macro-harbor-22", "reply macro 22", "macro", "Seeded reply macro 22 for harbor.", 3);
        save("macro-harbor-23", "reply macro 23", "macro", "Seeded reply macro 23 for harbor.", 4);
        save("macro-harbor-24", "reply macro 24", "macro", "Seeded reply macro 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new MacroCommand(externalId, title, lane, detail, true, priority));
    }
}
