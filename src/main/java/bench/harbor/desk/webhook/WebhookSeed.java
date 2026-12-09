package bench.harbor.desk.webhook;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class WebhookSeed implements CommandLineRunner {
    private final WebhookService service;
    private final WebhookRepository repository;

    public WebhookSeed(WebhookService service, WebhookRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("webhook-harbor-01", "webhook delivery 1", "webhook", "Seeded webhook delivery 1 for harbor.", 2);
        save("webhook-harbor-02", "webhook delivery 2", "webhook", "Seeded webhook delivery 2 for harbor.", 3);
        save("webhook-harbor-03", "webhook delivery 3", "webhook", "Seeded webhook delivery 3 for harbor.", 4);
        save("webhook-harbor-04", "webhook delivery 4", "webhook", "Seeded webhook delivery 4 for harbor.", 5);
        save("webhook-harbor-05", "webhook delivery 5", "webhook", "Seeded webhook delivery 5 for harbor.", 1);
        save("webhook-harbor-06", "webhook delivery 6", "webhook", "Seeded webhook delivery 6 for harbor.", 2);
        save("webhook-harbor-07", "webhook delivery 7", "webhook", "Seeded webhook delivery 7 for harbor.", 3);
        save("webhook-harbor-08", "webhook delivery 8", "webhook", "Seeded webhook delivery 8 for harbor.", 4);
        save("webhook-harbor-09", "webhook delivery 9", "webhook", "Seeded webhook delivery 9 for harbor.", 5);
        save("webhook-harbor-10", "webhook delivery 10", "webhook", "Seeded webhook delivery 10 for harbor.", 1);
        save("webhook-harbor-11", "webhook delivery 11", "webhook", "Seeded webhook delivery 11 for harbor.", 2);
        save("webhook-harbor-12", "webhook delivery 12", "webhook", "Seeded webhook delivery 12 for harbor.", 3);
        save("webhook-harbor-13", "webhook delivery 13", "webhook", "Seeded webhook delivery 13 for harbor.", 4);
        save("webhook-harbor-14", "webhook delivery 14", "webhook", "Seeded webhook delivery 14 for harbor.", 5);
        save("webhook-harbor-15", "webhook delivery 15", "webhook", "Seeded webhook delivery 15 for harbor.", 1);
        save("webhook-harbor-16", "webhook delivery 16", "webhook", "Seeded webhook delivery 16 for harbor.", 2);
        save("webhook-harbor-17", "webhook delivery 17", "webhook", "Seeded webhook delivery 17 for harbor.", 3);
        save("webhook-harbor-18", "webhook delivery 18", "webhook", "Seeded webhook delivery 18 for harbor.", 4);
        save("webhook-harbor-19", "webhook delivery 19", "webhook", "Seeded webhook delivery 19 for harbor.", 5);
        save("webhook-harbor-20", "webhook delivery 20", "webhook", "Seeded webhook delivery 20 for harbor.", 1);
        save("webhook-harbor-21", "webhook delivery 21", "webhook", "Seeded webhook delivery 21 for harbor.", 2);
        save("webhook-harbor-22", "webhook delivery 22", "webhook", "Seeded webhook delivery 22 for harbor.", 3);
        save("webhook-harbor-23", "webhook delivery 23", "webhook", "Seeded webhook delivery 23 for harbor.", 4);
        save("webhook-harbor-24", "webhook delivery 24", "webhook", "Seeded webhook delivery 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new WebhookCommand(externalId, title, lane, detail, true, priority));
    }
}
