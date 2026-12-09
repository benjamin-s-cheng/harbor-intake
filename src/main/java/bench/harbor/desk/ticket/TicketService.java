package bench.harbor.desk.ticket;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TicketService {
    private final TicketRepository repository;
    private final TicketPolicy policy;
    private final TicketMapper mapper;

    public TicketService(TicketRepository repository, TicketPolicy policy, TicketMapper mapper) {
        this.repository = repository;
        this.policy = policy;
        this.mapper = mapper;
    }

    @Transactional
    public TicketView save(TicketCommand command) {
        String note = policy.decide("save", command.detail(), command.priority());
        if (note.startsWith("block:")) {
            throw new DeskException("ticket", note);
        }
        TicketEntity row = repository.findByExternalId(command.externalId()).orElseGet(TicketEntity::new);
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
    public TicketView close(String externalId, String detail) {
        TicketEntity row = load(externalId);
        String note = policy.decide("close", detail, row.getPriority());
        if (note.startsWith("block:") || note.startsWith("hold:")) {
            throw new DeskException("ticket", note);
        }
        row.setOpenItem(false);
        row.setDetail(detail == null ? row.getDetail() : detail.trim());
        row.setUpdatedAt(Instant.now());
        return mapper.toView(repository.save(row), note);
    }

    @Transactional
    public TicketView reopen(String externalId) {
        TicketEntity row = load(externalId);
        String note = policy.decide("reopen", row.getDetail(), row.getPriority());
        if (note.startsWith("block:")) {
            throw new DeskException("ticket", note);
        }
        row.setOpenItem(true);
        row.setUpdatedAt(Instant.now());
        return mapper.toView(repository.save(row), note);
    }

    @Transactional
    public TicketView assign(String externalId, String lane) {
        if (lane == null || lane.isBlank()) {
            throw new DeskException("ticket", "lane is required");
        }
        TicketEntity row = load(externalId);
        String note = policy.decide("assign", row.getDetail(), row.getPriority());
        if (note.startsWith("block:")) {
            throw new DeskException("ticket", note);
        }
        row.setLane(lane.trim());
        row.setUpdatedAt(Instant.now());
        return mapper.toView(repository.save(row), note);
    }

    @Transactional(readOnly = true)
    public TicketView get(String externalId) {
        return mapper.toView(load(externalId), "allow:get");
    }

    @Transactional(readOnly = true)
    public List<TicketView> search(String query, boolean openOnly, int limit) {
        String needle = query == null ? "" : query.toLowerCase(Locale.ROOT);
        int cap = limit <= 0 ? 20 : Math.min(limit, 100);
        List<TicketView> found = new ArrayList<>();
        for (TicketEntity row : repository.findByOpenItemTrueOrderByPriorityDesc()) {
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
            for (TicketEntity row : repository.findAll()) {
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
        for (TicketEntity row : repository.findByOpenItemTrueOrderByPriorityDesc()) {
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

    private TicketEntity load(String externalId) {
        return repository.findByExternalId(externalId).orElseThrow(
                () -> new DeskException("ticket", "missing " + externalId));
    }
}
