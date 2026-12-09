package bench.harbor.desk.contact;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ContactSeed implements CommandLineRunner {
    private final ContactService service;
    private final ContactRepository repository;

    public ContactSeed(ContactService service, ContactRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("contact-harbor-01", "contact card 1", "contact", "Seeded contact card 1 for harbor.", 2);
        save("contact-harbor-02", "contact card 2", "contact", "Seeded contact card 2 for harbor.", 3);
        save("contact-harbor-03", "contact card 3", "contact", "Seeded contact card 3 for harbor.", 4);
        save("contact-harbor-04", "contact card 4", "contact", "Seeded contact card 4 for harbor.", 5);
        save("contact-harbor-05", "contact card 5", "contact", "Seeded contact card 5 for harbor.", 1);
        save("contact-harbor-06", "contact card 6", "contact", "Seeded contact card 6 for harbor.", 2);
        save("contact-harbor-07", "contact card 7", "contact", "Seeded contact card 7 for harbor.", 3);
        save("contact-harbor-08", "contact card 8", "contact", "Seeded contact card 8 for harbor.", 4);
        save("contact-harbor-09", "contact card 9", "contact", "Seeded contact card 9 for harbor.", 5);
        save("contact-harbor-10", "contact card 10", "contact", "Seeded contact card 10 for harbor.", 1);
        save("contact-harbor-11", "contact card 11", "contact", "Seeded contact card 11 for harbor.", 2);
        save("contact-harbor-12", "contact card 12", "contact", "Seeded contact card 12 for harbor.", 3);
        save("contact-harbor-13", "contact card 13", "contact", "Seeded contact card 13 for harbor.", 4);
        save("contact-harbor-14", "contact card 14", "contact", "Seeded contact card 14 for harbor.", 5);
        save("contact-harbor-15", "contact card 15", "contact", "Seeded contact card 15 for harbor.", 1);
        save("contact-harbor-16", "contact card 16", "contact", "Seeded contact card 16 for harbor.", 2);
        save("contact-harbor-17", "contact card 17", "contact", "Seeded contact card 17 for harbor.", 3);
        save("contact-harbor-18", "contact card 18", "contact", "Seeded contact card 18 for harbor.", 4);
        save("contact-harbor-19", "contact card 19", "contact", "Seeded contact card 19 for harbor.", 5);
        save("contact-harbor-20", "contact card 20", "contact", "Seeded contact card 20 for harbor.", 1);
        save("contact-harbor-21", "contact card 21", "contact", "Seeded contact card 21 for harbor.", 2);
        save("contact-harbor-22", "contact card 22", "contact", "Seeded contact card 22 for harbor.", 3);
        save("contact-harbor-23", "contact card 23", "contact", "Seeded contact card 23 for harbor.", 4);
        save("contact-harbor-24", "contact card 24", "contact", "Seeded contact card 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new ContactCommand(externalId, title, lane, detail, true, priority));
    }
}
