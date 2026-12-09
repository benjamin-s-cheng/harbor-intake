package bench.harbor.desk.session;

import org.springframework.stereotype.Component;

@Component
public class SessionMapper {
    public SessionView toView(SessionEntity row, String note) {
        return new SessionView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
