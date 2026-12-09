package bench.harbor.desk.outage;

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
public class OutageController {
    private final OutageService service;

    public OutageController(OutageService service) {
        this.service = service;
    }

    @PostMapping("/api/outage")
    public OutageView save(@Valid @RequestBody OutageCommand command) {
        return service.save(command);
    }

    @PostMapping("/api/outage/{externalId}/close")
    public OutageView close(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.close(externalId, body.getOrDefault("detail", ""));
    }

    @PostMapping("/api/outage/{externalId}/reopen")
    public OutageView reopen(@PathVariable String externalId) {
        return service.reopen(externalId);
    }

    @PostMapping("/api/outage/{externalId}/assign")
    public OutageView assign(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.assign(externalId, body.getOrDefault("lane", ""));
    }

    @GetMapping("/api/outage/{externalId}")
    public OutageView get(@PathVariable String externalId) {
        return service.get(externalId);
    }

    @GetMapping("/api/outage")
    public List<OutageView> search(
            @RequestParam(name = "q", required = false) String query,
            @RequestParam(name = "open", defaultValue = "true") boolean openOnly,
            @RequestParam(name = "limit", defaultValue = "20") int limit) {
        return service.search(query, openOnly, limit);
    }

    @PostMapping("/api/outage/sweep")
    public Map<String, Integer> sweep() {
        return Map.of("closed", service.sweep());
    }
}
