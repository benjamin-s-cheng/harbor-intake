package bench.harbor.desk.policy;

public record PolicyView(
        String externalId,
        String title,
        String lane,
        String detail,
        boolean openItem,
        int priority,
        String note) {
}
