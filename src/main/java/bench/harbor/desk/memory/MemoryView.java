package bench.harbor.desk.memory;

public record MemoryView(
        String externalId,
        String title,
        String lane,
        String detail,
        boolean openItem,
        int priority,
        String note) {
}
