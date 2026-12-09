package bench.harbor.desk.policy;

import org.springframework.stereotype.Component;

@Component
public class PolicyMapper {
    public PolicyView toView(PolicyEntity row, String note) {
        return new PolicyView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
