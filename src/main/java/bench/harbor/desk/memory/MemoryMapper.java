package bench.harbor.desk.memory;

import org.springframework.stereotype.Component;

@Component
public class MemoryMapper {
    public MemoryView toView(MemoryEntity row, String note) {
        return new MemoryView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
