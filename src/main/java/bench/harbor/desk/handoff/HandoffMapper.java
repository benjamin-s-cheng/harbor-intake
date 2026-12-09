package bench.harbor.desk.handoff;

import org.springframework.stereotype.Component;

@Component
public class HandoffMapper {
    public HandoffView toView(HandoffEntity row, String note) {
        return new HandoffView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
