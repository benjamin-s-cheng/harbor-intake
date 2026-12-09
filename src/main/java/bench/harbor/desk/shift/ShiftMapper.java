package bench.harbor.desk.shift;

import org.springframework.stereotype.Component;

@Component
public class ShiftMapper {
    public ShiftView toView(ShiftEntity row, String note) {
        return new ShiftView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
