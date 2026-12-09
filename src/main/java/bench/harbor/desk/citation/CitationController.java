package bench.harbor.desk.citation;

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
public class CitationController {
    private final CitationService service;

    public CitationController(CitationService service) {
        this.service = service;
    }

    @PostMapping("/api/citation")
    public CitationView save(@Valid @RequestBody CitationCommand command) {
        return service.save(command);
    }

    @PostMapping("/api/citation/{externalId}/close")
    public CitationView close(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.close(externalId, body.getOrDefault("detail", ""));
    }

    @PostMapping("/api/citation/{externalId}/reopen")
    public CitationView reopen(@PathVariable String externalId) {
        return service.reopen(externalId);
    }

    @PostMapping("/api/citation/{externalId}/assign")
    public CitationView assign(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.assign(externalId, body.getOrDefault("lane", ""));
    }

    @GetMapping("/api/citation/{externalId}")
    public CitationView get(@PathVariable String externalId) {
        return service.get(externalId);
    }

    @GetMapping("/api/citation")
    public List<CitationView> search(
            @RequestParam(name = "q", required = false) String query,
            @RequestParam(name = "open", defaultValue = "true") boolean openOnly,
            @RequestParam(name = "limit", defaultValue = "20") int limit) {
        return service.search(query, openOnly, limit);
    }

    @PostMapping("/api/citation/sweep")
    public Map<String, Integer> sweep() {
        return Map.of("closed", service.sweep());
    }
}
