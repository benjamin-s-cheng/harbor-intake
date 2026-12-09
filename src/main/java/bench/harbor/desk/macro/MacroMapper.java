package bench.harbor.desk.macro;

import org.springframework.stereotype.Component;

@Component
public class MacroMapper {
    public MacroView toView(MacroEntity row, String note) {
        return new MacroView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
