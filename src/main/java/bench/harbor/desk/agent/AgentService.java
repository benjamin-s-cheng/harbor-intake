package bench.harbor.desk.agent;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AgentService {
    private final AgentRepository repository;
    private final AgentPolicy policy;
    private final AgentMapper mapper;

    public AgentService(AgentRepository repository, AgentPolicy policy, AgentMapper mapper) {
        this.repository = repository;
        this.policy = policy;
        this.mapper = mapper;
    }

    @Transactional
    public AgentView save(AgentCommand command) {
        String note = policy.decide("save", command.detail(), command.priority());
        if (note.startsWith("block:")) {
            throw new DeskException("agent", note);
        }
        AgentEntity row = repository.findByExternalId(command.externalId()).orElseGet(AgentEntity::new);
        row.setExternalId(command.externalId().trim());
        row.setTitle(command.title().trim());
        row.setLane(command.lane().trim());
        row.setDetail(command.detail() == null ? "" : command.detail().trim());
        row.setOpenItem(true);
        row.setPriority(command.priority());
        row.setUpdatedAt(Instant.now());
        return mapper.toView(repository.save(row), note);
    }

    @Transactional
    public AgentView close(String externalId, String detail) {
        AgentEntity row = load(externalId);
        String note = policy.decide("close", detail, row.getPriority());
        if (note.startsWith("block:") || note.startsWith("hold:")) {
            throw new DeskException("agent", note);
        }
        row.setOpenItem(false);
        row.setDetail(detail == null ? row.getDetail() : detail.trim());
        row.setUpdatedAt(Instant.now());
        return mapper.toView(repository.save(row), note);
    }

    @Transactional
    public AgentView reopen(String externalId) {
        AgentEntity row = load(externalId);
        String note = policy.decide("reopen", row.getDetail(), row.getPriority());
        if (note.startsWith("block:")) {
            throw new DeskException("agent", note);
        }
        row.setOpenItem(true);
        row.setUpdatedAt(Instant.now());
        return mapper.toView(repository.save(row), note);
    }

    @Transactional
    public AgentView assign(String externalId, String lane) {
        if (lane == null || lane.isBlank()) {
            throw new DeskException("agent", "lane is required");
        }
        AgentEntity row = load(externalId);
        String note = policy.decide("assign", row.getDetail(), row.getPriority());
        if (note.startsWith("block:")) {
            throw new DeskException("agent", note);
        }
        row.setLane(lane.trim());
        row.setUpdatedAt(Instant.now());
        return mapper.toView(repository.save(row), note);
    }

    @Transactional(readOnly = true)
    public AgentView get(String externalId) {
        return mapper.toView(load(externalId), "allow:get");
    }

    @Transactional(readOnly = true)
    public List<AgentView> search(String query, boolean openOnly, int limit) {
        String needle = query == null ? "" : query.toLowerCase(Locale.ROOT);
        int cap = limit <= 0 ? 20 : Math.min(limit, 100);
        List<AgentView> found = new ArrayList<>();
        for (AgentEntity row : repository.findByOpenItemTrueOrderByPriorityDesc()) {
            if (!openOnly && !row.getOpenItem()) {
                continue;
            }
            String hay = (row.getTitle() + " " + row.getDetail() + " " + row.getLane()).toLowerCase(Locale.ROOT);
            if (!needle.isBlank() && !hay.contains(needle)) {
                continue;
            }
            found.add(mapper.toView(row, "allow:search"));
            if (found.size() >= cap) {
                break;
            }
        }
        if (!openOnly) {
            for (AgentEntity row : repository.findAll()) {
                if (row.getOpenItem()) {
                    continue;
                }
                String hay = (row.getTitle() + " " + row.getDetail()).toLowerCase(Locale.ROOT);
                if (!needle.isBlank() && !hay.contains(needle)) {
                    continue;
                }
                found.add(mapper.toView(row, "allow:search"));
                if (found.size() >= cap) {
                    break;
                }
            }
        }
        return found;
    }

    @Transactional
    public int sweep() {
        int closed = 0;
        for (AgentEntity row : repository.findByOpenItemTrueOrderByPriorityDesc()) {
            if (row.getPriority() > 2) {
                continue;
            }
            String note = policy.decide("close", row.getDetail(), row.getPriority());
            if (note.startsWith("block:") || note.startsWith("hold:")) {
                continue;
            }
            row.setOpenItem(false);
            row.setUpdatedAt(Instant.now());
            repository.save(row);
            closed++;
        }
        return closed;
    }

    private AgentEntity load(String externalId) {
        return repository.findByExternalId(externalId).orElseThrow(
                () -> new DeskException("agent", "missing " + externalId));
    }
}
