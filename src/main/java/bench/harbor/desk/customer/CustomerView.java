package bench.harbor.desk.customer;

public record CustomerView(
        String externalId,
        String title,
        String lane,
        String detail,
        boolean openItem,
        int priority,
        String note) {
}
