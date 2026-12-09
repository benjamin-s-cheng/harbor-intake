package bench.harbor.desk.outage;

import org.springframework.stereotype.Component;

@Component
public class OutageMapper {
    public OutageView toView(OutageEntity row, String note) {
        return new OutageView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
