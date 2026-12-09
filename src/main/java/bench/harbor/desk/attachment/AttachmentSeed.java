package bench.harbor.desk.attachment;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AttachmentSeed implements CommandLineRunner {
    private final AttachmentService service;
    private final AttachmentRepository repository;

    public AttachmentSeed(AttachmentService service, AttachmentRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("attachment-harbor-01", "file attachment 1", "attachment", "Seeded file attachment 1 for harbor.", 2);
        save("attachment-harbor-02", "file attachment 2", "attachment", "Seeded file attachment 2 for harbor.", 3);
        save("attachment-harbor-03", "file attachment 3", "attachment", "Seeded file attachment 3 for harbor.", 4);
        save("attachment-harbor-04", "file attachment 4", "attachment", "Seeded file attachment 4 for harbor.", 5);
        save("attachment-harbor-05", "file attachment 5", "attachment", "Seeded file attachment 5 for harbor.", 1);
        save("attachment-harbor-06", "file attachment 6", "attachment", "Seeded file attachment 6 for harbor.", 2);
        save("attachment-harbor-07", "file attachment 7", "attachment", "Seeded file attachment 7 for harbor.", 3);
        save("attachment-harbor-08", "file attachment 8", "attachment", "Seeded file attachment 8 for harbor.", 4);
        save("attachment-harbor-09", "file attachment 9", "attachment", "Seeded file attachment 9 for harbor.", 5);
        save("attachment-harbor-10", "file attachment 10", "attachment", "Seeded file attachment 10 for harbor.", 1);
        save("attachment-harbor-11", "file attachment 11", "attachment", "Seeded file attachment 11 for harbor.", 2);
        save("attachment-harbor-12", "file attachment 12", "attachment", "Seeded file attachment 12 for harbor.", 3);
        save("attachment-harbor-13", "file attachment 13", "attachment", "Seeded file attachment 13 for harbor.", 4);
        save("attachment-harbor-14", "file attachment 14", "attachment", "Seeded file attachment 14 for harbor.", 5);
        save("attachment-harbor-15", "file attachment 15", "attachment", "Seeded file attachment 15 for harbor.", 1);
        save("attachment-harbor-16", "file attachment 16", "attachment", "Seeded file attachment 16 for harbor.", 2);
        save("attachment-harbor-17", "file attachment 17", "attachment", "Seeded file attachment 17 for harbor.", 3);
        save("attachment-harbor-18", "file attachment 18", "attachment", "Seeded file attachment 18 for harbor.", 4);
        save("attachment-harbor-19", "file attachment 19", "attachment", "Seeded file attachment 19 for harbor.", 5);
        save("attachment-harbor-20", "file attachment 20", "attachment", "Seeded file attachment 20 for harbor.", 1);
        save("attachment-harbor-21", "file attachment 21", "attachment", "Seeded file attachment 21 for harbor.", 2);
        save("attachment-harbor-22", "file attachment 22", "attachment", "Seeded file attachment 22 for harbor.", 3);
        save("attachment-harbor-23", "file attachment 23", "attachment", "Seeded file attachment 23 for harbor.", 4);
        save("attachment-harbor-24", "file attachment 24", "attachment", "Seeded file attachment 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new AttachmentCommand(externalId, title, lane, detail, true, priority));
    }
}
