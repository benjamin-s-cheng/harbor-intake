package bench.harbor.desk.queue;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class QueueService {
    private final QueueRepository repository;
    private final QueuePolicy policy;
    private final QueueMapper mapper;

    public QueueService(QueueRepository repository, QueuePolicy policy, QueueMapper mapper) {
        this.repository = repository;
        this.policy = policy;
        this.mapper = mapper;
    }

    @Transactional
    public QueueView save(QueueCommand command) {
        String note = policy.decide("save", command.detail(), command.priority());
        if (note.startsWith("block:")) {
            throw new DeskException("queue", note);
        }
        QueueEntity row = repository.findByExternalId(command.externalId()).orElseGet(QueueEntity::new);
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
    public QueueView close(String externalId, String detail) {
        QueueEntity row = load(externalId);
        String note = policy.decide("close", detail, row.getPriority());
        if (note.startsWith("block:") || note.startsWith("hold:")) {
            throw new DeskException("queue", note);
        }
        row.setOpenItem(false);
        row.setDetail(detail == null ? row.getDetail() : detail.trim());
        row.setUpdatedAt(Instant.now());
        return mapper.toView(repository.save(row), note);
    }

    @Transactional
    public QueueView reopen(String externalId) {
        QueueEntity row = load(externalId);
        String note = policy.decide("reopen", row.getDetail(), row.getPriority());
        if (note.startsWith("block:")) {
            throw new DeskException("queue", note);
        }
        row.setOpenItem(true);
        row.setUpdatedAt(Instant.now());
        return mapper.toView(repository.save(row), note);
    }

    @Transactional
    public QueueView assign(String externalId, String lane) {
        if (lane == null || lane.isBlank()) {
            throw new DeskException("queue", "lane is required");
        }
        QueueEntity row = load(externalId);
        String note = policy.decide("assign", row.getDetail(), row.getPriority());
        if (note.startsWith("block:")) {
            throw new DeskException("queue", note);
        }
        row.setLane(lane.trim());
        row.setUpdatedAt(Instant.now());
        return mapper.toView(repository.save(row), note);
    }

    @Transactional(readOnly = true)
    public QueueView get(String externalId) {
        return mapper.toView(load(externalId), "allow:get");
    }

    @Transactional(readOnly = true)
    public List<QueueView> search(String query, boolean openOnly, int limit) {
        String needle = query == null ? "" : query.toLowerCase(Locale.ROOT);
        int cap = limit <= 0 ? 20 : Math.min(limit, 100);
        List<QueueView> found = new ArrayList<>();
        for (QueueEntity row : repository.findByOpenItemTrueOrderByPriorityDesc()) {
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
            for (QueueEntity row : repository.findAll()) {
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
        for (QueueEntity row : repository.findByOpenItemTrueOrderByPriorityDesc()) {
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

    private QueueEntity load(String externalId) {
        return repository.findByExternalId(externalId).orElseThrow(
                () -> new DeskException("queue", "missing " + externalId));
    }
}
