package bench.harbor.intake;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class IntakeService {
    public record Ticket(String id, String intent, String text, String reply) {}

    private final IntentClassifier classifier = new IntentClassifier();
    private final PolicyBook policies = new PolicyBook();
    private final Drafter drafter = new Drafter();
    private final List<Ticket> tickets = new CopyOnWriteArrayList<>();

    public Ticket intake(String text) {
        String intent = classifier.classify(text);
        PolicyBook.Limits limits = policies.limits(intent);
        String reply = drafter.draft(text, intent, limits);
        Ticket ticket = new Ticket("T-" + UUID.randomUUID().toString().substring(0, 8), intent, text, reply);
        tickets.add(ticket);
        return ticket;
    }

    public List<Ticket> tickets() {
        return new ArrayList<>(tickets);
    }
}
