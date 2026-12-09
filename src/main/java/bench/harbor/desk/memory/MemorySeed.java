package bench.harbor.desk.memory;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MemorySeed implements CommandLineRunner {
    private final MemoryService service;
    private final MemoryRepository repository;

    public MemorySeed(MemoryService service, MemoryRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("memory-harbor-01", "memory edge 1", "memory", "Seeded memory edge 1 for harbor.", 2);
        save("memory-harbor-02", "memory edge 2", "memory", "Seeded memory edge 2 for harbor.", 3);
        save("memory-harbor-03", "memory edge 3", "memory", "Seeded memory edge 3 for harbor.", 4);
        save("memory-harbor-04", "memory edge 4", "memory", "Seeded memory edge 4 for harbor.", 5);
        save("memory-harbor-05", "memory edge 5", "memory", "Seeded memory edge 5 for harbor.", 1);
        save("memory-harbor-06", "memory edge 6", "memory", "Seeded memory edge 6 for harbor.", 2);
        save("memory-harbor-07", "memory edge 7", "memory", "Seeded memory edge 7 for harbor.", 3);
        save("memory-harbor-08", "memory edge 8", "memory", "Seeded memory edge 8 for harbor.", 4);
        save("memory-harbor-09", "memory edge 9", "memory", "Seeded memory edge 9 for harbor.", 5);
        save("memory-harbor-10", "memory edge 10", "memory", "Seeded memory edge 10 for harbor.", 1);
        save("memory-harbor-11", "memory edge 11", "memory", "Seeded memory edge 11 for harbor.", 2);
        save("memory-harbor-12", "memory edge 12", "memory", "Seeded memory edge 12 for harbor.", 3);
        save("memory-harbor-13", "memory edge 13", "memory", "Seeded memory edge 13 for harbor.", 4);
        save("memory-harbor-14", "memory edge 14", "memory", "Seeded memory edge 14 for harbor.", 5);
        save("memory-harbor-15", "memory edge 15", "memory", "Seeded memory edge 15 for harbor.", 1);
        save("memory-harbor-16", "memory edge 16", "memory", "Seeded memory edge 16 for harbor.", 2);
        save("memory-harbor-17", "memory edge 17", "memory", "Seeded memory edge 17 for harbor.", 3);
        save("memory-harbor-18", "memory edge 18", "memory", "Seeded memory edge 18 for harbor.", 4);
        save("memory-harbor-19", "memory edge 19", "memory", "Seeded memory edge 19 for harbor.", 5);
        save("memory-harbor-20", "memory edge 20", "memory", "Seeded memory edge 20 for harbor.", 1);
        save("memory-harbor-21", "memory edge 21", "memory", "Seeded memory edge 21 for harbor.", 2);
        save("memory-harbor-22", "memory edge 22", "memory", "Seeded memory edge 22 for harbor.", 3);
        save("memory-harbor-23", "memory edge 23", "memory", "Seeded memory edge 23 for harbor.", 4);
        save("memory-harbor-24", "memory edge 24", "memory", "Seeded memory edge 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new MemoryCommand(externalId, title, lane, detail, true, priority));
    }
}
