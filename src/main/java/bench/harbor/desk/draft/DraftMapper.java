package bench.harbor.desk.draft;

import org.springframework.stereotype.Component;

@Component
public class DraftMapper {
    public DraftView toView(DraftEntity row, String note) {
        return new DraftView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
