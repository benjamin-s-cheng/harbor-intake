package bench.harbor.desk.report;

public record ReportView(
        String externalId,
        String title,
        String lane,
        String detail,
        boolean openItem,
        int priority,
        String note) {
}
