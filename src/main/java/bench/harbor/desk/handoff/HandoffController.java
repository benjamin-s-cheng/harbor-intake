package bench.harbor.desk.handoff;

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
public class HandoffController {
    private final HandoffService service;

    public HandoffController(HandoffService service) {
        this.service = service;
    }

    @PostMapping("/api/handoff")
    public HandoffView save(@Valid @RequestBody HandoffCommand command) {
        return service.save(command);
    }

    @PostMapping("/api/handoff/{externalId}/close")
    public HandoffView close(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.close(externalId, body.getOrDefault("detail", ""));
    }

    @PostMapping("/api/handoff/{externalId}/reopen")
    public HandoffView reopen(@PathVariable String externalId) {
        return service.reopen(externalId);
    }

    @PostMapping("/api/handoff/{externalId}/assign")
    public HandoffView assign(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.assign(externalId, body.getOrDefault("lane", ""));
    }

    @GetMapping("/api/handoff/{externalId}")
    public HandoffView get(@PathVariable String externalId) {
        return service.get(externalId);
    }

    @GetMapping("/api/handoff")
    public List<HandoffView> search(
            @RequestParam(name = "q", required = false) String query,
            @RequestParam(name = "open", defaultValue = "true") boolean openOnly,
            @RequestParam(name = "limit", defaultValue = "20") int limit) {
        return service.search(query, openOnly, limit);
    }

    @PostMapping("/api/handoff/sweep")
    public Map<String, Integer> sweep() {
        return Map.of("closed", service.sweep());
    }
}
