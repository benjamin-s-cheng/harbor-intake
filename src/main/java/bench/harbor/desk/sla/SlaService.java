package bench.harbor.desk.sla;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SlaService {
    private final SlaRepository repository;
    private final SlaPolicy policy;
    private final SlaMapper mapper;

    public SlaService(SlaRepository repository, SlaPolicy policy, SlaMapper mapper) {
        this.repository = repository;
        this.policy = policy;
        this.mapper = mapper;
    }

    @Transactional
    public SlaView save(SlaCommand command) {
        String note = policy.decide("save", command.detail(), command.priority());
        if (note.startsWith("block:")) {
            throw new DeskException("sla", note);
        }
        SlaEntity row = repository.findByExternalId(command.externalId()).orElseGet(SlaEntity::new);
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
    public SlaView close(String externalId, String detail) {
        SlaEntity row = load(externalId);
        String note = policy.decide("close", detail, row.getPriority());
        if (note.startsWith("block:") || note.startsWith("hold:")) {
            throw new DeskException("sla", note);
        }
        row.setOpenItem(false);
        row.setDetail(detail == null ? row.getDetail() : detail.trim());
        row.setUpdatedAt(Instant.now());
        return mapper.toView(repository.save(row), note);
    }

    @Transactional
    public SlaView reopen(String externalId) {
        SlaEntity row = load(externalId);
        String note = policy.decide("reopen", row.getDetail(), row.getPriority());
        if (note.startsWith("block:")) {
            throw new DeskException("sla", note);
        }
        row.setOpenItem(true);
        row.setUpdatedAt(Instant.now());
        return mapper.toView(repository.save(row), note);
    }

    @Transactional
    public SlaView assign(String externalId, String lane) {
        if (lane == null || lane.isBlank()) {
            throw new DeskException("sla", "lane is required");
        }
        SlaEntity row = load(externalId);
        String note = policy.decide("assign", row.getDetail(), row.getPriority());
        if (note.startsWith("block:")) {
            throw new DeskException("sla", note);
        }
        row.setLane(lane.trim());
        row.setUpdatedAt(Instant.now());
        return mapper.toView(repository.save(row), note);
    }

    @Transactional(readOnly = true)
    public SlaView get(String externalId) {
        return mapper.toView(load(externalId), "allow:get");
    }

    @Transactional(readOnly = true)
    public List<SlaView> search(String query, boolean openOnly, int limit) {
        String needle = query == null ? "" : query.toLowerCase(Locale.ROOT);
        int cap = limit <= 0 ? 20 : Math.min(limit, 100);
        List<SlaView> found = new ArrayList<>();
        for (SlaEntity row : repository.findByOpenItemTrueOrderByPriorityDesc()) {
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
            for (SlaEntity row : repository.findAll()) {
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
        for (SlaEntity row : repository.findByOpenItemTrueOrderByPriorityDesc()) {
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

    private SlaEntity load(String externalId) {
        return repository.findByExternalId(externalId).orElseThrow(
                () -> new DeskException("sla", "missing " + externalId));
    }
}
