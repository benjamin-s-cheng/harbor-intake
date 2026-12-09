package bench.harbor.desk.invoice;

public record InvoiceView(
        String externalId,
        String title,
        String lane,
        String detail,
        boolean openItem,
        int priority,
        String note) {
}
