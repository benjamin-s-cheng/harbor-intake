package bench.harbor.desk;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class DeskExceptionAdvice {
    @ExceptionHandler(DeskException.class)
    public ResponseEntity<Map<String, String>> handle(DeskException exception) {
        return ResponseEntity.badRequest().body(Map.of("error", exception.getMessage()));
    }
}
