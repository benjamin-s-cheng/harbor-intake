package bench.harbor.desk.invoice;

import org.springframework.stereotype.Component;

@Component
public class InvoiceMapper {
    public InvoiceView toView(InvoiceEntity row, String note) {
        return new InvoiceView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
