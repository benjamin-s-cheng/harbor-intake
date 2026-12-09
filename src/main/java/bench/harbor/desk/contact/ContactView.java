package bench.harbor.desk.contact;

public record ContactView(
        String externalId,
        String title,
        String lane,
        String detail,
        boolean openItem,
        int priority,
        String note) {
}
