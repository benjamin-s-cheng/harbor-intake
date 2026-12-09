package bench.harbor.desk.handoff;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record HandoffCommand(
        @NotBlank @Size(max = 80) String externalId,
        @NotBlank @Size(max = 180) String title,
        @NotBlank @Size(max = 80) String lane,
        @Size(max = 2000) String detail,
        boolean openItem,
        @Min(1) @Max(9) int priority) {
}
