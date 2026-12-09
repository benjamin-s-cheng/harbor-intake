package bench.harbor.desk.macro;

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
public class MacroController {
    private final MacroService service;

    public MacroController(MacroService service) {
        this.service = service;
    }

    @PostMapping("/api/macro")
    public MacroView save(@Valid @RequestBody MacroCommand command) {
        return service.save(command);
    }

    @PostMapping("/api/macro/{externalId}/close")
    public MacroView close(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.close(externalId, body.getOrDefault("detail", ""));
    }

    @PostMapping("/api/macro/{externalId}/reopen")
    public MacroView reopen(@PathVariable String externalId) {
        return service.reopen(externalId);
    }

    @PostMapping("/api/macro/{externalId}/assign")
    public MacroView assign(@PathVariable String externalId, @RequestBody Map<String, String> body) {
        return service.assign(externalId, body.getOrDefault("lane", ""));
    }

    @GetMapping("/api/macro/{externalId}")
    public MacroView get(@PathVariable String externalId) {
        return service.get(externalId);
    }

    @GetMapping("/api/macro")
    public List<MacroView> search(
            @RequestParam(name = "q", required = false) String query,
            @RequestParam(name = "open", defaultValue = "true") boolean openOnly,
            @RequestParam(name = "limit", defaultValue = "20") int limit) {
        return service.search(query, openOnly, limit);
    }

    @PostMapping("/api/macro/sweep")
    public Map<String, Integer> sweep() {
        return Map.of("closed", service.sweep());
    }
}
