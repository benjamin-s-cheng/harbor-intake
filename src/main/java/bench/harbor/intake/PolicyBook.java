package bench.harbor.intake;

import java.util.List;
import java.util.Map;

public class PolicyBook {
    public record Limits(String intent, List<String> may, List<String> mustNot) {}

    private static final Map<String, Limits> BOOK = Map.of(
            "billing", new Limits("billing",
                    List.of("point at the invoice file", "say a person will look"),
                    List.of("promise a refund", "ask for a card number")),
            "access", new Limits("access",
                    List.of("point at the reset link", "say a lock clears in 15 minutes"),
                    List.of("ask for a password")),
            "outage", new Limits("outage",
                    List.of("acknowledge the report", "write it down"),
                    List.of("invent an ETA")),
            "other", new Limits("other",
                    List.of("ask what they need"),
                    List.of("guess a policy"))
    );

    public Limits limits(String intent) {
        return BOOK.getOrDefault(intent, BOOK.get("other"));
    }
}
