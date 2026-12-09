package bench.harbor.desk.note;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class NoteSeed implements CommandLineRunner {
    private final NoteService service;
    private final NoteRepository repository;

    public NoteSeed(NoteService service, NoteRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("note-harbor-01", "bench note 1", "note", "Seeded bench note 1 for harbor.", 2);
        save("note-harbor-02", "bench note 2", "note", "Seeded bench note 2 for harbor.", 3);
        save("note-harbor-03", "bench note 3", "note", "Seeded bench note 3 for harbor.", 4);
        save("note-harbor-04", "bench note 4", "note", "Seeded bench note 4 for harbor.", 5);
        save("note-harbor-05", "bench note 5", "note", "Seeded bench note 5 for harbor.", 1);
        save("note-harbor-06", "bench note 6", "note", "Seeded bench note 6 for harbor.", 2);
        save("note-harbor-07", "bench note 7", "note", "Seeded bench note 7 for harbor.", 3);
        save("note-harbor-08", "bench note 8", "note", "Seeded bench note 8 for harbor.", 4);
        save("note-harbor-09", "bench note 9", "note", "Seeded bench note 9 for harbor.", 5);
        save("note-harbor-10", "bench note 10", "note", "Seeded bench note 10 for harbor.", 1);
        save("note-harbor-11", "bench note 11", "note", "Seeded bench note 11 for harbor.", 2);
        save("note-harbor-12", "bench note 12", "note", "Seeded bench note 12 for harbor.", 3);
        save("note-harbor-13", "bench note 13", "note", "Seeded bench note 13 for harbor.", 4);
        save("note-harbor-14", "bench note 14", "note", "Seeded bench note 14 for harbor.", 5);
        save("note-harbor-15", "bench note 15", "note", "Seeded bench note 15 for harbor.", 1);
        save("note-harbor-16", "bench note 16", "note", "Seeded bench note 16 for harbor.", 2);
        save("note-harbor-17", "bench note 17", "note", "Seeded bench note 17 for harbor.", 3);
        save("note-harbor-18", "bench note 18", "note", "Seeded bench note 18 for harbor.", 4);
        save("note-harbor-19", "bench note 19", "note", "Seeded bench note 19 for harbor.", 5);
        save("note-harbor-20", "bench note 20", "note", "Seeded bench note 20 for harbor.", 1);
        save("note-harbor-21", "bench note 21", "note", "Seeded bench note 21 for harbor.", 2);
        save("note-harbor-22", "bench note 22", "note", "Seeded bench note 22 for harbor.", 3);
        save("note-harbor-23", "bench note 23", "note", "Seeded bench note 23 for harbor.", 4);
        save("note-harbor-24", "bench note 24", "note", "Seeded bench note 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new NoteCommand(externalId, title, lane, detail, true, priority));
    }
}
