package bench.harbor.desk.comment;

import org.springframework.stereotype.Component;

@Component
public class CommentMapper {
    public CommentView toView(CommentEntity row, String note) {
        return new CommentView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
