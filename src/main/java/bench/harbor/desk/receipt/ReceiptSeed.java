package bench.harbor.desk.receipt;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ReceiptSeed implements CommandLineRunner {
    private final ReceiptService service;
    private final ReceiptRepository repository;

    public ReceiptSeed(ReceiptService service, ReceiptRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("receipt-harbor-01", "payment receipt 1", "receipt", "Seeded payment receipt 1 for harbor.", 2);
        save("receipt-harbor-02", "payment receipt 2", "receipt", "Seeded payment receipt 2 for harbor.", 3);
        save("receipt-harbor-03", "payment receipt 3", "receipt", "Seeded payment receipt 3 for harbor.", 4);
        save("receipt-harbor-04", "payment receipt 4", "receipt", "Seeded payment receipt 4 for harbor.", 5);
        save("receipt-harbor-05", "payment receipt 5", "receipt", "Seeded payment receipt 5 for harbor.", 1);
        save("receipt-harbor-06", "payment receipt 6", "receipt", "Seeded payment receipt 6 for harbor.", 2);
        save("receipt-harbor-07", "payment receipt 7", "receipt", "Seeded payment receipt 7 for harbor.", 3);
        save("receipt-harbor-08", "payment receipt 8", "receipt", "Seeded payment receipt 8 for harbor.", 4);
        save("receipt-harbor-09", "payment receipt 9", "receipt", "Seeded payment receipt 9 for harbor.", 5);
        save("receipt-harbor-10", "payment receipt 10", "receipt", "Seeded payment receipt 10 for harbor.", 1);
        save("receipt-harbor-11", "payment receipt 11", "receipt", "Seeded payment receipt 11 for harbor.", 2);
        save("receipt-harbor-12", "payment receipt 12", "receipt", "Seeded payment receipt 12 for harbor.", 3);
        save("receipt-harbor-13", "payment receipt 13", "receipt", "Seeded payment receipt 13 for harbor.", 4);
        save("receipt-harbor-14", "payment receipt 14", "receipt", "Seeded payment receipt 14 for harbor.", 5);
        save("receipt-harbor-15", "payment receipt 15", "receipt", "Seeded payment receipt 15 for harbor.", 1);
        save("receipt-harbor-16", "payment receipt 16", "receipt", "Seeded payment receipt 16 for harbor.", 2);
        save("receipt-harbor-17", "payment receipt 17", "receipt", "Seeded payment receipt 17 for harbor.", 3);
        save("receipt-harbor-18", "payment receipt 18", "receipt", "Seeded payment receipt 18 for harbor.", 4);
        save("receipt-harbor-19", "payment receipt 19", "receipt", "Seeded payment receipt 19 for harbor.", 5);
        save("receipt-harbor-20", "payment receipt 20", "receipt", "Seeded payment receipt 20 for harbor.", 1);
        save("receipt-harbor-21", "payment receipt 21", "receipt", "Seeded payment receipt 21 for harbor.", 2);
        save("receipt-harbor-22", "payment receipt 22", "receipt", "Seeded payment receipt 22 for harbor.", 3);
        save("receipt-harbor-23", "payment receipt 23", "receipt", "Seeded payment receipt 23 for harbor.", 4);
        save("receipt-harbor-24", "payment receipt 24", "receipt", "Seeded payment receipt 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new ReceiptCommand(externalId, title, lane, detail, true, priority));
    }
}
