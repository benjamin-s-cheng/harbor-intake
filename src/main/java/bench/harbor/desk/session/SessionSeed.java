package bench.harbor.desk.session;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SessionSeed implements CommandLineRunner {
    private final SessionService service;
    private final SessionRepository repository;

    public SessionSeed(SessionService service, SessionRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("session-harbor-01", "chat session 1", "session", "Seeded chat session 1 for harbor.", 2);
        save("session-harbor-02", "chat session 2", "session", "Seeded chat session 2 for harbor.", 3);
        save("session-harbor-03", "chat session 3", "session", "Seeded chat session 3 for harbor.", 4);
        save("session-harbor-04", "chat session 4", "session", "Seeded chat session 4 for harbor.", 5);
        save("session-harbor-05", "chat session 5", "session", "Seeded chat session 5 for harbor.", 1);
        save("session-harbor-06", "chat session 6", "session", "Seeded chat session 6 for harbor.", 2);
        save("session-harbor-07", "chat session 7", "session", "Seeded chat session 7 for harbor.", 3);
        save("session-harbor-08", "chat session 8", "session", "Seeded chat session 8 for harbor.", 4);
        save("session-harbor-09", "chat session 9", "session", "Seeded chat session 9 for harbor.", 5);
        save("session-harbor-10", "chat session 10", "session", "Seeded chat session 10 for harbor.", 1);
        save("session-harbor-11", "chat session 11", "session", "Seeded chat session 11 for harbor.", 2);
        save("session-harbor-12", "chat session 12", "session", "Seeded chat session 12 for harbor.", 3);
        save("session-harbor-13", "chat session 13", "session", "Seeded chat session 13 for harbor.", 4);
        save("session-harbor-14", "chat session 14", "session", "Seeded chat session 14 for harbor.", 5);
        save("session-harbor-15", "chat session 15", "session", "Seeded chat session 15 for harbor.", 1);
        save("session-harbor-16", "chat session 16", "session", "Seeded chat session 16 for harbor.", 2);
        save("session-harbor-17", "chat session 17", "session", "Seeded chat session 17 for harbor.", 3);
        save("session-harbor-18", "chat session 18", "session", "Seeded chat session 18 for harbor.", 4);
        save("session-harbor-19", "chat session 19", "session", "Seeded chat session 19 for harbor.", 5);
        save("session-harbor-20", "chat session 20", "session", "Seeded chat session 20 for harbor.", 1);
        save("session-harbor-21", "chat session 21", "session", "Seeded chat session 21 for harbor.", 2);
        save("session-harbor-22", "chat session 22", "session", "Seeded chat session 22 for harbor.", 3);
        save("session-harbor-23", "chat session 23", "session", "Seeded chat session 23 for harbor.", 4);
        save("session-harbor-24", "chat session 24", "session", "Seeded chat session 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new SessionCommand(externalId, title, lane, detail, true, priority));
    }
}
