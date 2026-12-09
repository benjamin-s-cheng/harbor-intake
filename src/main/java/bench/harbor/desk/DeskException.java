package bench.harbor.desk;

public class DeskException extends RuntimeException {
    public DeskException(String resource, String message) {
        super(resource + ": " + message);
    }
}
