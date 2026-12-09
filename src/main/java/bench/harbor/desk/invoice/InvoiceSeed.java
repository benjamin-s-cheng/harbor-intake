package bench.harbor.desk.invoice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class InvoiceSeed implements CommandLineRunner {
    private final InvoiceService service;
    private final InvoiceRepository repository;

    public InvoiceSeed(InvoiceService service, InvoiceRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("invoice-harbor-01", "invoice row 1", "invoice", "Seeded invoice row 1 for harbor.", 2);
        save("invoice-harbor-02", "invoice row 2", "invoice", "Seeded invoice row 2 for harbor.", 3);
        save("invoice-harbor-03", "invoice row 3", "invoice", "Seeded invoice row 3 for harbor.", 4);
        save("invoice-harbor-04", "invoice row 4", "invoice", "Seeded invoice row 4 for harbor.", 5);
        save("invoice-harbor-05", "invoice row 5", "invoice", "Seeded invoice row 5 for harbor.", 1);
        save("invoice-harbor-06", "invoice row 6", "invoice", "Seeded invoice row 6 for harbor.", 2);
        save("invoice-harbor-07", "invoice row 7", "invoice", "Seeded invoice row 7 for harbor.", 3);
        save("invoice-harbor-08", "invoice row 8", "invoice", "Seeded invoice row 8 for harbor.", 4);
        save("invoice-harbor-09", "invoice row 9", "invoice", "Seeded invoice row 9 for harbor.", 5);
        save("invoice-harbor-10", "invoice row 10", "invoice", "Seeded invoice row 10 for harbor.", 1);
        save("invoice-harbor-11", "invoice row 11", "invoice", "Seeded invoice row 11 for harbor.", 2);
        save("invoice-harbor-12", "invoice row 12", "invoice", "Seeded invoice row 12 for harbor.", 3);
        save("invoice-harbor-13", "invoice row 13", "invoice", "Seeded invoice row 13 for harbor.", 4);
        save("invoice-harbor-14", "invoice row 14", "invoice", "Seeded invoice row 14 for harbor.", 5);
        save("invoice-harbor-15", "invoice row 15", "invoice", "Seeded invoice row 15 for harbor.", 1);
        save("invoice-harbor-16", "invoice row 16", "invoice", "Seeded invoice row 16 for harbor.", 2);
        save("invoice-harbor-17", "invoice row 17", "invoice", "Seeded invoice row 17 for harbor.", 3);
        save("invoice-harbor-18", "invoice row 18", "invoice", "Seeded invoice row 18 for harbor.", 4);
        save("invoice-harbor-19", "invoice row 19", "invoice", "Seeded invoice row 19 for harbor.", 5);
        save("invoice-harbor-20", "invoice row 20", "invoice", "Seeded invoice row 20 for harbor.", 1);
        save("invoice-harbor-21", "invoice row 21", "invoice", "Seeded invoice row 21 for harbor.", 2);
        save("invoice-harbor-22", "invoice row 22", "invoice", "Seeded invoice row 22 for harbor.", 3);
        save("invoice-harbor-23", "invoice row 23", "invoice", "Seeded invoice row 23 for harbor.", 4);
        save("invoice-harbor-24", "invoice row 24", "invoice", "Seeded invoice row 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new InvoiceCommand(externalId, title, lane, detail, true, priority));
    }
}
