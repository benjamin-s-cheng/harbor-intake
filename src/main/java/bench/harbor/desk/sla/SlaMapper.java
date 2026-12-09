package bench.harbor.desk.sla;

import org.springframework.stereotype.Component;

@Component
public class SlaMapper {
    public SlaView toView(SlaEntity row, String note) {
        return new SlaView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
