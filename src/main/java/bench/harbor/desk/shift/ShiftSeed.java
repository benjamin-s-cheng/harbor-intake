package bench.harbor.desk.shift;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ShiftSeed implements CommandLineRunner {
    private final ShiftService service;
    private final ShiftRepository repository;

    public ShiftSeed(ShiftService service, ShiftRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("shift-harbor-01", "on-call shift 1", "shift", "Seeded on-call shift 1 for harbor.", 2);
        save("shift-harbor-02", "on-call shift 2", "shift", "Seeded on-call shift 2 for harbor.", 3);
        save("shift-harbor-03", "on-call shift 3", "shift", "Seeded on-call shift 3 for harbor.", 4);
        save("shift-harbor-04", "on-call shift 4", "shift", "Seeded on-call shift 4 for harbor.", 5);
        save("shift-harbor-05", "on-call shift 5", "shift", "Seeded on-call shift 5 for harbor.", 1);
        save("shift-harbor-06", "on-call shift 6", "shift", "Seeded on-call shift 6 for harbor.", 2);
        save("shift-harbor-07", "on-call shift 7", "shift", "Seeded on-call shift 7 for harbor.", 3);
        save("shift-harbor-08", "on-call shift 8", "shift", "Seeded on-call shift 8 for harbor.", 4);
        save("shift-harbor-09", "on-call shift 9", "shift", "Seeded on-call shift 9 for harbor.", 5);
        save("shift-harbor-10", "on-call shift 10", "shift", "Seeded on-call shift 10 for harbor.", 1);
        save("shift-harbor-11", "on-call shift 11", "shift", "Seeded on-call shift 11 for harbor.", 2);
        save("shift-harbor-12", "on-call shift 12", "shift", "Seeded on-call shift 12 for harbor.", 3);
        save("shift-harbor-13", "on-call shift 13", "shift", "Seeded on-call shift 13 for harbor.", 4);
        save("shift-harbor-14", "on-call shift 14", "shift", "Seeded on-call shift 14 for harbor.", 5);
        save("shift-harbor-15", "on-call shift 15", "shift", "Seeded on-call shift 15 for harbor.", 1);
        save("shift-harbor-16", "on-call shift 16", "shift", "Seeded on-call shift 16 for harbor.", 2);
        save("shift-harbor-17", "on-call shift 17", "shift", "Seeded on-call shift 17 for harbor.", 3);
        save("shift-harbor-18", "on-call shift 18", "shift", "Seeded on-call shift 18 for harbor.", 4);
        save("shift-harbor-19", "on-call shift 19", "shift", "Seeded on-call shift 19 for harbor.", 5);
        save("shift-harbor-20", "on-call shift 20", "shift", "Seeded on-call shift 20 for harbor.", 1);
        save("shift-harbor-21", "on-call shift 21", "shift", "Seeded on-call shift 21 for harbor.", 2);
        save("shift-harbor-22", "on-call shift 22", "shift", "Seeded on-call shift 22 for harbor.", 3);
        save("shift-harbor-23", "on-call shift 23", "shift", "Seeded on-call shift 23 for harbor.", 4);
        save("shift-harbor-24", "on-call shift 24", "shift", "Seeded on-call shift 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new ShiftCommand(externalId, title, lane, detail, true, priority));
    }
}
