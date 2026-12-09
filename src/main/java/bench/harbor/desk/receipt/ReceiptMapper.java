package bench.harbor.desk.receipt;

import org.springframework.stereotype.Component;

@Component
public class ReceiptMapper {
    public ReceiptView toView(ReceiptEntity row, String note) {
        return new ReceiptView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
