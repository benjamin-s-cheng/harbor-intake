package bench.harbor.desk.queue;

import org.springframework.stereotype.Component;

@Component
public class QueueMapper {
    public QueueView toView(QueueEntity row, String note) {
        return new QueueView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
