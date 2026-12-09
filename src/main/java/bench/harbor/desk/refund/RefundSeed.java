package bench.harbor.desk.refund;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class RefundSeed implements CommandLineRunner {
    private final RefundService service;
    private final RefundRepository repository;

    public RefundSeed(RefundService service, RefundRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("refund-harbor-01", "refund request 1", "refund", "Seeded refund request 1 for harbor.", 2);
        save("refund-harbor-02", "refund request 2", "refund", "Seeded refund request 2 for harbor.", 3);
        save("refund-harbor-03", "refund request 3", "refund", "Seeded refund request 3 for harbor.", 4);
        save("refund-harbor-04", "refund request 4", "refund", "Seeded refund request 4 for harbor.", 5);
        save("refund-harbor-05", "refund request 5", "refund", "Seeded refund request 5 for harbor.", 1);
        save("refund-harbor-06", "refund request 6", "refund", "Seeded refund request 6 for harbor.", 2);
        save("refund-harbor-07", "refund request 7", "refund", "Seeded refund request 7 for harbor.", 3);
        save("refund-harbor-08", "refund request 8", "refund", "Seeded refund request 8 for harbor.", 4);
        save("refund-harbor-09", "refund request 9", "refund", "Seeded refund request 9 for harbor.", 5);
        save("refund-harbor-10", "refund request 10", "refund", "Seeded refund request 10 for harbor.", 1);
        save("refund-harbor-11", "refund request 11", "refund", "Seeded refund request 11 for harbor.", 2);
        save("refund-harbor-12", "refund request 12", "refund", "Seeded refund request 12 for harbor.", 3);
        save("refund-harbor-13", "refund request 13", "refund", "Seeded refund request 13 for harbor.", 4);
        save("refund-harbor-14", "refund request 14", "refund", "Seeded refund request 14 for harbor.", 5);
        save("refund-harbor-15", "refund request 15", "refund", "Seeded refund request 15 for harbor.", 1);
        save("refund-harbor-16", "refund request 16", "refund", "Seeded refund request 16 for harbor.", 2);
        save("refund-harbor-17", "refund request 17", "refund", "Seeded refund request 17 for harbor.", 3);
        save("refund-harbor-18", "refund request 18", "refund", "Seeded refund request 18 for harbor.", 4);
        save("refund-harbor-19", "refund request 19", "refund", "Seeded refund request 19 for harbor.", 5);
        save("refund-harbor-20", "refund request 20", "refund", "Seeded refund request 20 for harbor.", 1);
        save("refund-harbor-21", "refund request 21", "refund", "Seeded refund request 21 for harbor.", 2);
        save("refund-harbor-22", "refund request 22", "refund", "Seeded refund request 22 for harbor.", 3);
        save("refund-harbor-23", "refund request 23", "refund", "Seeded refund request 23 for harbor.", 4);
        save("refund-harbor-24", "refund request 24", "refund", "Seeded refund request 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new RefundCommand(externalId, title, lane, detail, true, priority));
    }
}
