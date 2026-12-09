package bench.harbor.desk.playbook;

public record PlaybookView(
        String externalId,
        String title,
        String lane,
        String detail,
        boolean openItem,
        int priority,
        String note) {
}
