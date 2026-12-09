package bench.harbor.desk.playbook;

import org.springframework.stereotype.Component;

@Component
public class PlaybookMapper {
    public PlaybookView toView(PlaybookEntity row, String note) {
        return new PlaybookView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
