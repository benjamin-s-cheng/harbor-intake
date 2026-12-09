package bench.harbor.desk.agent;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AgentSeed implements CommandLineRunner {
    private final AgentService service;
    private final AgentRepository repository;

    public AgentSeed(AgentService service, AgentRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("agent-harbor-01", "desk agent 1", "agent", "Seeded desk agent 1 for harbor.", 2);
        save("agent-harbor-02", "desk agent 2", "agent", "Seeded desk agent 2 for harbor.", 3);
        save("agent-harbor-03", "desk agent 3", "agent", "Seeded desk agent 3 for harbor.", 4);
        save("agent-harbor-04", "desk agent 4", "agent", "Seeded desk agent 4 for harbor.", 5);
        save("agent-harbor-05", "desk agent 5", "agent", "Seeded desk agent 5 for harbor.", 1);
        save("agent-harbor-06", "desk agent 6", "agent", "Seeded desk agent 6 for harbor.", 2);
        save("agent-harbor-07", "desk agent 7", "agent", "Seeded desk agent 7 for harbor.", 3);
        save("agent-harbor-08", "desk agent 8", "agent", "Seeded desk agent 8 for harbor.", 4);
        save("agent-harbor-09", "desk agent 9", "agent", "Seeded desk agent 9 for harbor.", 5);
        save("agent-harbor-10", "desk agent 10", "agent", "Seeded desk agent 10 for harbor.", 1);
        save("agent-harbor-11", "desk agent 11", "agent", "Seeded desk agent 11 for harbor.", 2);
        save("agent-harbor-12", "desk agent 12", "agent", "Seeded desk agent 12 for harbor.", 3);
        save("agent-harbor-13", "desk agent 13", "agent", "Seeded desk agent 13 for harbor.", 4);
        save("agent-harbor-14", "desk agent 14", "agent", "Seeded desk agent 14 for harbor.", 5);
        save("agent-harbor-15", "desk agent 15", "agent", "Seeded desk agent 15 for harbor.", 1);
        save("agent-harbor-16", "desk agent 16", "agent", "Seeded desk agent 16 for harbor.", 2);
        save("agent-harbor-17", "desk agent 17", "agent", "Seeded desk agent 17 for harbor.", 3);
        save("agent-harbor-18", "desk agent 18", "agent", "Seeded desk agent 18 for harbor.", 4);
        save("agent-harbor-19", "desk agent 19", "agent", "Seeded desk agent 19 for harbor.", 5);
        save("agent-harbor-20", "desk agent 20", "agent", "Seeded desk agent 20 for harbor.", 1);
        save("agent-harbor-21", "desk agent 21", "agent", "Seeded desk agent 21 for harbor.", 2);
        save("agent-harbor-22", "desk agent 22", "agent", "Seeded desk agent 22 for harbor.", 3);
        save("agent-harbor-23", "desk agent 23", "agent", "Seeded desk agent 23 for harbor.", 4);
        save("agent-harbor-24", "desk agent 24", "agent", "Seeded desk agent 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new AgentCommand(externalId, title, lane, detail, true, priority));
    }
}
