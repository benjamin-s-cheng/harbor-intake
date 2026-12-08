package bench.harbor.intake;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class IntentClassifier {
    private static final Map<String, String[]> CUES = new LinkedHashMap<>();

    static {
        CUES.put("billing", new String[] {"invoice", "charged", "refund", "payment"});
        CUES.put("access", new String[] {"login", "password", "locked", "permission"});
        CUES.put("outage", new String[] {"down", "outage", "timeout", "status page"});
    }

    public String classify(String text) {
        String lowered = text == null ? "" : text.toLowerCase(Locale.ROOT);
        String best = "other";
        int bestScore = 0;
        for (Map.Entry<String, String[]> entry : CUES.entrySet()) {
            int score = 0;
            for (String cue : entry.getValue()) {
                if (lowered.contains(cue)) {
                    score++;
                }
            }
            if (score > bestScore) {
                bestScore = score;
                best = entry.getKey();
            }
        }
        return best;
    }
}
