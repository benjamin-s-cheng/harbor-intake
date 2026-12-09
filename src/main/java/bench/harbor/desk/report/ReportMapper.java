package bench.harbor.desk.report;

import org.springframework.stereotype.Component;

@Component
public class ReportMapper {
    public ReportView toView(ReportEntity row, String note) {
        return new ReportView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
