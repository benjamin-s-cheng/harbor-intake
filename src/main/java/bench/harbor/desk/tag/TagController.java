package bench.harbor.desk.tag;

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
public class TagController {
    private final TagService service;

    public TagController(TagService service) {
        this.service = service;
    }

    @PostMapping("/api/tag")
    public TagView save(@Valid @RequestBody TagCommand command) {
        return service.save(command);
    }

    @PostMapping("/api/tag/{externalId}/close")
    public TagView close(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.close(externalId, body.getOrDefault("detail", ""));
    }

    @PostMapping("/api/tag/{externalId}/reopen")
    public TagView reopen(@PathVariable String externalId) {
        return service.reopen(externalId);
    }

    @PostMapping("/api/tag/{externalId}/assign")
    public TagView assign(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.assign(externalId, body.getOrDefault("lane", ""));
    }

    @GetMapping("/api/tag/{externalId}")
    public TagView get(@PathVariable String externalId) {
        return service.get(externalId);
    }

    @GetMapping("/api/tag")
    public List<TagView> search(
            @RequestParam(name = "q", required = false) String query,
            @RequestParam(name = "open", defaultValue = "true") boolean openOnly,
            @RequestParam(name = "limit", defaultValue = "20") int limit) {
        return service.search(query, openOnly, limit);
    }

    @PostMapping("/api/tag/sweep")
    public Map<String, Integer> sweep() {
        return Map.of("closed", service.sweep());
    }
}
