package bench.harbor.desk.audit;

import org.springframework.stereotype.Component;

@Component
public class AuditMapper {
    public AuditView toView(AuditEntity row, String note) {
        return new AuditView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
