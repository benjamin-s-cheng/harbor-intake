package bench.harbor.desk.shift;

public record ShiftView(
        String externalId,
        String title,
        String lane,
        String detail,
        boolean openItem,
        int priority,
        String note) {
}
