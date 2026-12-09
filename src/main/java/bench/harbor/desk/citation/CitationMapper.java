package bench.harbor.desk.citation;

import org.springframework.stereotype.Component;

@Component
public class CitationMapper {
    public CitationView toView(CitationEntity row, String note) {
        return new CitationView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
