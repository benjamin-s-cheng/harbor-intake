package bench.harbor.desk.comment;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CommentSeed implements CommandLineRunner {
    private final CommentService service;
    private final CommentRepository repository;

    public CommentSeed(CommentService service, CommentRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("comment-harbor-01", "thread comment 1", "comment", "Seeded thread comment 1 for harbor.", 2);
        save("comment-harbor-02", "thread comment 2", "comment", "Seeded thread comment 2 for harbor.", 3);
        save("comment-harbor-03", "thread comment 3", "comment", "Seeded thread comment 3 for harbor.", 4);
        save("comment-harbor-04", "thread comment 4", "comment", "Seeded thread comment 4 for harbor.", 5);
        save("comment-harbor-05", "thread comment 5", "comment", "Seeded thread comment 5 for harbor.", 1);
        save("comment-harbor-06", "thread comment 6", "comment", "Seeded thread comment 6 for harbor.", 2);
        save("comment-harbor-07", "thread comment 7", "comment", "Seeded thread comment 7 for harbor.", 3);
        save("comment-harbor-08", "thread comment 8", "comment", "Seeded thread comment 8 for harbor.", 4);
        save("comment-harbor-09", "thread comment 9", "comment", "Seeded thread comment 9 for harbor.", 5);
        save("comment-harbor-10", "thread comment 10", "comment", "Seeded thread comment 10 for harbor.", 1);
        save("comment-harbor-11", "thread comment 11", "comment", "Seeded thread comment 11 for harbor.", 2);
        save("comment-harbor-12", "thread comment 12", "comment", "Seeded thread comment 12 for harbor.", 3);
        save("comment-harbor-13", "thread comment 13", "comment", "Seeded thread comment 13 for harbor.", 4);
        save("comment-harbor-14", "thread comment 14", "comment", "Seeded thread comment 14 for harbor.", 5);
        save("comment-harbor-15", "thread comment 15", "comment", "Seeded thread comment 15 for harbor.", 1);
        save("comment-harbor-16", "thread comment 16", "comment", "Seeded thread comment 16 for harbor.", 2);
        save("comment-harbor-17", "thread comment 17", "comment", "Seeded thread comment 17 for harbor.", 3);
        save("comment-harbor-18", "thread comment 18", "comment", "Seeded thread comment 18 for harbor.", 4);
        save("comment-harbor-19", "thread comment 19", "comment", "Seeded thread comment 19 for harbor.", 5);
        save("comment-harbor-20", "thread comment 20", "comment", "Seeded thread comment 20 for harbor.", 1);
        save("comment-harbor-21", "thread comment 21", "comment", "Seeded thread comment 21 for harbor.", 2);
        save("comment-harbor-22", "thread comment 22", "comment", "Seeded thread comment 22 for harbor.", 3);
        save("comment-harbor-23", "thread comment 23", "comment", "Seeded thread comment 23 for harbor.", 4);
        save("comment-harbor-24", "thread comment 24", "comment", "Seeded thread comment 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new CommentCommand(externalId, title, lane, detail, true, priority));
    }
}
