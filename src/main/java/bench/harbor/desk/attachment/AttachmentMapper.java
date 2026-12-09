package bench.harbor.desk.attachment;

import org.springframework.stereotype.Component;

@Component
public class AttachmentMapper {
    public AttachmentView toView(AttachmentEntity row, String note) {
        return new AttachmentView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
