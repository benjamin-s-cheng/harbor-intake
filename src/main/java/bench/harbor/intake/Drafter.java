package bench.harbor.intake;

public class Drafter {
    public String draft(String text, String intent, PolicyBook.Limits limits) {
        String lead = switch (intent) {
            case "billing" -> "I can look at the charge with you. I can't move money from this chat.";
            case "access" -> "I can point you at a reset. Don't send the password here.";
            case "outage" -> "I wrote this down. I don't have a time for a fix.";
            default -> "I don't have a lane for that yet.";
        };
        return lead
                + " You said: " + (text == null ? "" : text.trim())
                + " What I can do: " + String.join("; ", limits.may()) + "."
                + " What I won't do: " + String.join("; ", limits.mustNot()) + ".";
    }
}
