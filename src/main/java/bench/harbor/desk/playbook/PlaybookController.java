package bench.harbor.desk.playbook;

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
public class PlaybookController {
    private final PlaybookService service;

    public PlaybookController(PlaybookService service) {
        this.service = service;
    }

    @PostMapping("/api/playbook")
    public PlaybookView save(@Valid @RequestBody PlaybookCommand command) {
        return service.save(command);
    }

    @PostMapping("/api/playbook/{externalId}/close")
    public PlaybookView close(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.close(externalId, body.getOrDefault("detail", ""));
    }

    @PostMapping("/api/playbook/{externalId}/reopen")
    public PlaybookView reopen(@PathVariable String externalId) {
        return service.reopen(externalId);
    }

    @PostMapping("/api/playbook/{externalId}/assign")
    public PlaybookView assign(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.assign(externalId, body.getOrDefault("lane", ""));
    }

    @GetMapping("/api/playbook/{externalId}")
    public PlaybookView get(@PathVariable String externalId) {
        return service.get(externalId);
    }

    @GetMapping("/api/playbook")
    public List<PlaybookView> search(
            @RequestParam(name = "q", required = false) String query,
            @RequestParam(name = "open", defaultValue = "true") boolean openOnly,
            @RequestParam(name = "limit", defaultValue = "20") int limit) {
        return service.search(query, openOnly, limit);
    }

    @PostMapping("/api/playbook/sweep")
    public Map<String, Integer> sweep() {
        return Map.of("closed", service.sweep());
    }
}
