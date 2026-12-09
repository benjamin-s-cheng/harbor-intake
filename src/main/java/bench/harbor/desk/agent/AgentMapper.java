package bench.harbor.desk.agent;

import org.springframework.stereotype.Component;

@Component
public class AgentMapper {
    public AgentView toView(AgentEntity row, String note) {
        return new AgentView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
