package bench.harbor.desk.sla;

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
public class SlaController {
    private final SlaService service;

    public SlaController(SlaService service) {
        this.service = service;
    }

    @PostMapping("/api/sla")
    public SlaView save(@Valid @RequestBody SlaCommand command) {
        return service.save(command);
    }

    @PostMapping("/api/sla/{externalId}/close")
    public SlaView close(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.close(externalId, body.getOrDefault("detail", ""));
    }

    @PostMapping("/api/sla/{externalId}/reopen")
    public SlaView reopen(@PathVariable String externalId) {
        return service.reopen(externalId);
    }

    @PostMapping("/api/sla/{externalId}/assign")
    public SlaView assign(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.assign(externalId, body.getOrDefault("lane", ""));
    }

    @GetMapping("/api/sla/{externalId}")
    public SlaView get(@PathVariable String externalId) {
        return service.get(externalId);
    }

    @GetMapping("/api/sla")
    public List<SlaView> search(
            @RequestParam(name = "q", required = false) String query,
            @RequestParam(name = "open", defaultValue = "true") boolean openOnly,
            @RequestParam(name = "limit", defaultValue = "20") int limit) {
        return service.search(query, openOnly, limit);
    }

    @PostMapping("/api/sla/sweep")
    public Map<String, Integer> sweep() {
        return Map.of("closed", service.sweep());
    }
}
