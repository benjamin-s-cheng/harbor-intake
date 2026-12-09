package bench.harbor.desk.tag;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TagSeed implements CommandLineRunner {
    private final TagService service;
    private final TagRepository repository;

    public TagSeed(TagService service, TagRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("tag-harbor-01", "desk tag 1", "tag", "Seeded desk tag 1 for harbor.", 2);
        save("tag-harbor-02", "desk tag 2", "tag", "Seeded desk tag 2 for harbor.", 3);
        save("tag-harbor-03", "desk tag 3", "tag", "Seeded desk tag 3 for harbor.", 4);
        save("tag-harbor-04", "desk tag 4", "tag", "Seeded desk tag 4 for harbor.", 5);
        save("tag-harbor-05", "desk tag 5", "tag", "Seeded desk tag 5 for harbor.", 1);
        save("tag-harbor-06", "desk tag 6", "tag", "Seeded desk tag 6 for harbor.", 2);
        save("tag-harbor-07", "desk tag 7", "tag", "Seeded desk tag 7 for harbor.", 3);
        save("tag-harbor-08", "desk tag 8", "tag", "Seeded desk tag 8 for harbor.", 4);
        save("tag-harbor-09", "desk tag 9", "tag", "Seeded desk tag 9 for harbor.", 5);
        save("tag-harbor-10", "desk tag 10", "tag", "Seeded desk tag 10 for harbor.", 1);
        save("tag-harbor-11", "desk tag 11", "tag", "Seeded desk tag 11 for harbor.", 2);
        save("tag-harbor-12", "desk tag 12", "tag", "Seeded desk tag 12 for harbor.", 3);
        save("tag-harbor-13", "desk tag 13", "tag", "Seeded desk tag 13 for harbor.", 4);
        save("tag-harbor-14", "desk tag 14", "tag", "Seeded desk tag 14 for harbor.", 5);
        save("tag-harbor-15", "desk tag 15", "tag", "Seeded desk tag 15 for harbor.", 1);
        save("tag-harbor-16", "desk tag 16", "tag", "Seeded desk tag 16 for harbor.", 2);
        save("tag-harbor-17", "desk tag 17", "tag", "Seeded desk tag 17 for harbor.", 3);
        save("tag-harbor-18", "desk tag 18", "tag", "Seeded desk tag 18 for harbor.", 4);
        save("tag-harbor-19", "desk tag 19", "tag", "Seeded desk tag 19 for harbor.", 5);
        save("tag-harbor-20", "desk tag 20", "tag", "Seeded desk tag 20 for harbor.", 1);
        save("tag-harbor-21", "desk tag 21", "tag", "Seeded desk tag 21 for harbor.", 2);
        save("tag-harbor-22", "desk tag 22", "tag", "Seeded desk tag 22 for harbor.", 3);
        save("tag-harbor-23", "desk tag 23", "tag", "Seeded desk tag 23 for harbor.", 4);
        save("tag-harbor-24", "desk tag 24", "tag", "Seeded desk tag 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new TagCommand(externalId, title, lane, detail, true, priority));
    }
}
