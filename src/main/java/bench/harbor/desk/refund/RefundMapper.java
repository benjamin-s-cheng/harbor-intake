package bench.harbor.desk.refund;

import org.springframework.stereotype.Component;

@Component
public class RefundMapper {
    public RefundView toView(RefundEntity row, String note) {
        return new RefundView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
