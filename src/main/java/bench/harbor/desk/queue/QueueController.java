package bench.harbor.desk.queue;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class QueueController {
    private final QueueService service;

    public QueueController(QueueService service) {
        this.service = service;
    }

    @PostMapping("/api/queue")
    public QueueView save(@Valid @RequestBody QueueCommand command) {
        return service.save(command);
    }

    @PostMapping("/api/queue/{externalId}/close")
    public QueueView close(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.close(externalId, body.getOrDefault("detail", ""));
    }

    @PostMapping("/api/queue/{externalId}/reopen")
    public QueueView reopen(@PathVariable String externalId) {
        return service.reopen(externalId);
    }

    @PostMapping("/api/queue/{externalId}/assign")
    public QueueView assign(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.assign(externalId, body.getOrDefault("lane", ""));
    }

    @GetMapping("/api/queue/{externalId}")
    public QueueView get(@PathVariable String externalId) {
        return service.get(externalId);
    }

    @GetMapping("/api/queue")
    public List<QueueView> search(
            @RequestParam(name = "q", required = false) String query,
            @RequestParam(name = "open", defaultValue = "true") boolean openOnly,
            @RequestParam(name = "limit", defaultValue = "20") int limit) {
        return service.search(query, openOnly, limit);
    }

    @PostMapping("/api/queue/sweep")
    public Map<String, Integer> sweep() {
        return Map.of("closed", service.sweep());
    }
}
