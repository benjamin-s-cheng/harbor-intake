package bench.harbor.desk.note;

import org.springframework.stereotype.Component;

@Component
public class NoteMapper {
    public NoteView toView(NoteEntity row, String note) {
        return new NoteView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
