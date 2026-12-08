package bench.harbor.web;

import bench.harbor.intake.IntakeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class IntakeController {
    private final IntakeService intake;

    public IntakeController(IntakeService intake) {
        this.intake = intake;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of("ok", true, "open", intake.tickets().size());
    }

    @PostMapping("/intake")
    public IntakeService.Ticket intake(@RequestBody Map<String, String> body) {
        return intake.intake(body.getOrDefault("text", ""));
    }
}
