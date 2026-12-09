package bench.harbor.desk.audit;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AuditSeed implements CommandLineRunner {
    private final AuditService service;
    private final AuditRepository repository;

    public AuditSeed(AuditService service, AuditRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("audit-harbor-01", "audit event 1", "audit", "Seeded audit event 1 for harbor.", 2);
        save("audit-harbor-02", "audit event 2", "audit", "Seeded audit event 2 for harbor.", 3);
        save("audit-harbor-03", "audit event 3", "audit", "Seeded audit event 3 for harbor.", 4);
        save("audit-harbor-04", "audit event 4", "audit", "Seeded audit event 4 for harbor.", 5);
        save("audit-harbor-05", "audit event 5", "audit", "Seeded audit event 5 for harbor.", 1);
        save("audit-harbor-06", "audit event 6", "audit", "Seeded audit event 6 for harbor.", 2);
        save("audit-harbor-07", "audit event 7", "audit", "Seeded audit event 7 for harbor.", 3);
        save("audit-harbor-08", "audit event 8", "audit", "Seeded audit event 8 for harbor.", 4);
        save("audit-harbor-09", "audit event 9", "audit", "Seeded audit event 9 for harbor.", 5);
        save("audit-harbor-10", "audit event 10", "audit", "Seeded audit event 10 for harbor.", 1);
        save("audit-harbor-11", "audit event 11", "audit", "Seeded audit event 11 for harbor.", 2);
        save("audit-harbor-12", "audit event 12", "audit", "Seeded audit event 12 for harbor.", 3);
        save("audit-harbor-13", "audit event 13", "audit", "Seeded audit event 13 for harbor.", 4);
        save("audit-harbor-14", "audit event 14", "audit", "Seeded audit event 14 for harbor.", 5);
        save("audit-harbor-15", "audit event 15", "audit", "Seeded audit event 15 for harbor.", 1);
        save("audit-harbor-16", "audit event 16", "audit", "Seeded audit event 16 for harbor.", 2);
        save("audit-harbor-17", "audit event 17", "audit", "Seeded audit event 17 for harbor.", 3);
        save("audit-harbor-18", "audit event 18", "audit", "Seeded audit event 18 for harbor.", 4);
        save("audit-harbor-19", "audit event 19", "audit", "Seeded audit event 19 for harbor.", 5);
        save("audit-harbor-20", "audit event 20", "audit", "Seeded audit event 20 for harbor.", 1);
        save("audit-harbor-21", "audit event 21", "audit", "Seeded audit event 21 for harbor.", 2);
        save("audit-harbor-22", "audit event 22", "audit", "Seeded audit event 22 for harbor.", 3);
        save("audit-harbor-23", "audit event 23", "audit", "Seeded audit event 23 for harbor.", 4);
        save("audit-harbor-24", "audit event 24", "audit", "Seeded audit event 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new AuditCommand(externalId, title, lane, detail, true, priority));
    }
}
