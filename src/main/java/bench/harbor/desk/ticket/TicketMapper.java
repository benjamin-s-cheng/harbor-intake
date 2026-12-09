package bench.harbor.desk.ticket;

import org.springframework.stereotype.Component;

@Component
public class TicketMapper {
    public TicketView toView(TicketEntity row, String note) {
        return new TicketView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
