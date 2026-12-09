package bench.harbor.desk.webhook;

public record WebhookView(
        String externalId,
        String title,
        String lane,
        String detail,
        boolean openItem,
        int priority,
        String note) {
}
