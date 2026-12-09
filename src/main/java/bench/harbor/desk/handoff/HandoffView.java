package bench.harbor.desk.handoff;

public record HandoffView(
        String externalId,
        String title,
        String lane,
        String detail,
        boolean openItem,
        int priority,
        String note) {
}
