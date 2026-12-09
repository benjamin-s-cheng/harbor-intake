package bench.harbor.desk.audit;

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
public class AuditController {
    private final AuditService service;

    public AuditController(AuditService service) {
        this.service = service;
    }

    @PostMapping("/api/audit")
    public AuditView save(@Valid @RequestBody AuditCommand command) {
        return service.save(command);
    }

    @PostMapping("/api/audit/{externalId}/close")
    public AuditView close(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.close(externalId, body.getOrDefault("detail", ""));
    }

    @PostMapping("/api/audit/{externalId}/reopen")
    public AuditView reopen(@PathVariable String externalId) {
        return service.reopen(externalId);
    }

    @PostMapping("/api/audit/{externalId}/assign")
    public AuditView assign(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.assign(externalId, body.getOrDefault("lane", ""));
    }

    @GetMapping("/api/audit/{externalId}")
    public AuditView get(@PathVariable String externalId) {
        return service.get(externalId);
    }

    @GetMapping("/api/audit")
    public List<AuditView> search(
            @RequestParam(name = "q", required = false) String query,
            @RequestParam(name = "open", defaultValue = "true") boolean openOnly,
            @RequestParam(name = "limit", defaultValue = "20") int limit) {
        return service.search(query, openOnly, limit);
    }

    @PostMapping("/api/audit/sweep")
    public Map<String, Integer> sweep() {
        return Map.of("closed", service.sweep());
    }
}
