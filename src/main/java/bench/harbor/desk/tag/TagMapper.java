package bench.harbor.desk.tag;

import org.springframework.stereotype.Component;

@Component
public class TagMapper {
    public TagView toView(TagEntity row, String note) {
        return new TagView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
