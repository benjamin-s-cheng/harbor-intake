package bench.harbor.desk.policy;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class PolicySeed implements CommandLineRunner {
    private final PolicyService service;
    private final PolicyRepository repository;

    public PolicySeed(PolicyService service, PolicyRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("policy-harbor-01", "policy clause 1", "policy", "Seeded policy clause 1 for harbor.", 2);
        save("policy-harbor-02", "policy clause 2", "policy", "Seeded policy clause 2 for harbor.", 3);
        save("policy-harbor-03", "policy clause 3", "policy", "Seeded policy clause 3 for harbor.", 4);
        save("policy-harbor-04", "policy clause 4", "policy", "Seeded policy clause 4 for harbor.", 5);
        save("policy-harbor-05", "policy clause 5", "policy", "Seeded policy clause 5 for harbor.", 1);
        save("policy-harbor-06", "policy clause 6", "policy", "Seeded policy clause 6 for harbor.", 2);
        save("policy-harbor-07", "policy clause 7", "policy", "Seeded policy clause 7 for harbor.", 3);
        save("policy-harbor-08", "policy clause 8", "policy", "Seeded policy clause 8 for harbor.", 4);
        save("policy-harbor-09", "policy clause 9", "policy", "Seeded policy clause 9 for harbor.", 5);
        save("policy-harbor-10", "policy clause 10", "policy", "Seeded policy clause 10 for harbor.", 1);
        save("policy-harbor-11", "policy clause 11", "policy", "Seeded policy clause 11 for harbor.", 2);
        save("policy-harbor-12", "policy clause 12", "policy", "Seeded policy clause 12 for harbor.", 3);
        save("policy-harbor-13", "policy clause 13", "policy", "Seeded policy clause 13 for harbor.", 4);
        save("policy-harbor-14", "policy clause 14", "policy", "Seeded policy clause 14 for harbor.", 5);
        save("policy-harbor-15", "policy clause 15", "policy", "Seeded policy clause 15 for harbor.", 1);
        save("policy-harbor-16", "policy clause 16", "policy", "Seeded policy clause 16 for harbor.", 2);
        save("policy-harbor-17", "policy clause 17", "policy", "Seeded policy clause 17 for harbor.", 3);
        save("policy-harbor-18", "policy clause 18", "policy", "Seeded policy clause 18 for harbor.", 4);
        save("policy-harbor-19", "policy clause 19", "policy", "Seeded policy clause 19 for harbor.", 5);
        save("policy-harbor-20", "policy clause 20", "policy", "Seeded policy clause 20 for harbor.", 1);
        save("policy-harbor-21", "policy clause 21", "policy", "Seeded policy clause 21 for harbor.", 2);
        save("policy-harbor-22", "policy clause 22", "policy", "Seeded policy clause 22 for harbor.", 3);
        save("policy-harbor-23", "policy clause 23", "policy", "Seeded policy clause 23 for harbor.", 4);
        save("policy-harbor-24", "policy clause 24", "policy", "Seeded policy clause 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new PolicyCommand(externalId, title, lane, detail, true, priority));
    }
}
