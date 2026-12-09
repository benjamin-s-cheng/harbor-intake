package bench.harbor.desk.queue;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class QueueSeed implements CommandLineRunner {
    private final QueueService service;
    private final QueueRepository repository;

    public QueueSeed(QueueService service, QueueRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("queue-harbor-01", "intake queue 1", "queue", "Seeded intake queue 1 for harbor.", 2);
        save("queue-harbor-02", "intake queue 2", "queue", "Seeded intake queue 2 for harbor.", 3);
        save("queue-harbor-03", "intake queue 3", "queue", "Seeded intake queue 3 for harbor.", 4);
        save("queue-harbor-04", "intake queue 4", "queue", "Seeded intake queue 4 for harbor.", 5);
        save("queue-harbor-05", "intake queue 5", "queue", "Seeded intake queue 5 for harbor.", 1);
        save("queue-harbor-06", "intake queue 6", "queue", "Seeded intake queue 6 for harbor.", 2);
        save("queue-harbor-07", "intake queue 7", "queue", "Seeded intake queue 7 for harbor.", 3);
        save("queue-harbor-08", "intake queue 8", "queue", "Seeded intake queue 8 for harbor.", 4);
        save("queue-harbor-09", "intake queue 9", "queue", "Seeded intake queue 9 for harbor.", 5);
        save("queue-harbor-10", "intake queue 10", "queue", "Seeded intake queue 10 for harbor.", 1);
        save("queue-harbor-11", "intake queue 11", "queue", "Seeded intake queue 11 for harbor.", 2);
        save("queue-harbor-12", "intake queue 12", "queue", "Seeded intake queue 12 for harbor.", 3);
        save("queue-harbor-13", "intake queue 13", "queue", "Seeded intake queue 13 for harbor.", 4);
        save("queue-harbor-14", "intake queue 14", "queue", "Seeded intake queue 14 for harbor.", 5);
        save("queue-harbor-15", "intake queue 15", "queue", "Seeded intake queue 15 for harbor.", 1);
        save("queue-harbor-16", "intake queue 16", "queue", "Seeded intake queue 16 for harbor.", 2);
        save("queue-harbor-17", "intake queue 17", "queue", "Seeded intake queue 17 for harbor.", 3);
        save("queue-harbor-18", "intake queue 18", "queue", "Seeded intake queue 18 for harbor.", 4);
        save("queue-harbor-19", "intake queue 19", "queue", "Seeded intake queue 19 for harbor.", 5);
        save("queue-harbor-20", "intake queue 20", "queue", "Seeded intake queue 20 for harbor.", 1);
        save("queue-harbor-21", "intake queue 21", "queue", "Seeded intake queue 21 for harbor.", 2);
        save("queue-harbor-22", "intake queue 22", "queue", "Seeded intake queue 22 for harbor.", 3);
        save("queue-harbor-23", "intake queue 23", "queue", "Seeded intake queue 23 for harbor.", 4);
        save("queue-harbor-24", "intake queue 24", "queue", "Seeded intake queue 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new QueueCommand(externalId, title, lane, detail, true, priority));
    }
}
