package bench.harbor.desk.memory;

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
public class MemoryController {
    private final MemoryService service;

    public MemoryController(MemoryService service) {
        this.service = service;
    }

    @PostMapping("/api/memory")
    public MemoryView save(@Valid @RequestBody MemoryCommand command) {
        return service.save(command);
    }

    @PostMapping("/api/memory/{externalId}/close")
    public MemoryView close(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.close(externalId, body.getOrDefault("detail", ""));
    }

    @PostMapping("/api/memory/{externalId}/reopen")
    public MemoryView reopen(@PathVariable String externalId) {
        return service.reopen(externalId);
    }

    @PostMapping("/api/memory/{externalId}/assign")
    public MemoryView assign(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.assign(externalId, body.getOrDefault("lane", ""));
    }

    @GetMapping("/api/memory/{externalId}")
    public MemoryView get(@PathVariable String externalId) {
        return service.get(externalId);
    }

    @GetMapping("/api/memory")
    public List<MemoryView> search(
            @RequestParam(name = "q", required = false) String query,
            @RequestParam(name = "open", defaultValue = "true") boolean openOnly,
            @RequestParam(name = "limit", defaultValue = "20") int limit) {
        return service.search(query, openOnly, limit);
    }

    @PostMapping("/api/memory/sweep")
    public Map<String, Integer> sweep() {
        return Map.of("closed", service.sweep());
    }
}
