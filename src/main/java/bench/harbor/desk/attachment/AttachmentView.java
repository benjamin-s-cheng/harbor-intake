package bench.harbor.desk.attachment;

public record AttachmentView(
        String externalId,
        String title,
        String lane,
        String detail,
        boolean openItem,
        int priority,
        String note) {
}
