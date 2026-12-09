package bench.harbor.desk.ticket;

public record TicketView(
        String externalId,
        String title,
        String lane,
        String detail,
        boolean openItem,
        int priority,
        String note) {
}
