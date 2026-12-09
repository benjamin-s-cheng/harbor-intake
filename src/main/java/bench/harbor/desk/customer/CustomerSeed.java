package bench.harbor.desk.customer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CustomerSeed implements CommandLineRunner {
    private final CustomerService service;
    private final CustomerRepository repository;

    public CustomerSeed(CustomerService service, CustomerRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("customer-harbor-01", "shop customer 1", "customer", "Seeded shop customer 1 for harbor.", 2);
        save("customer-harbor-02", "shop customer 2", "customer", "Seeded shop customer 2 for harbor.", 3);
        save("customer-harbor-03", "shop customer 3", "customer", "Seeded shop customer 3 for harbor.", 4);
        save("customer-harbor-04", "shop customer 4", "customer", "Seeded shop customer 4 for harbor.", 5);
        save("customer-harbor-05", "shop customer 5", "customer", "Seeded shop customer 5 for harbor.", 1);
        save("customer-harbor-06", "shop customer 6", "customer", "Seeded shop customer 6 for harbor.", 2);
        save("customer-harbor-07", "shop customer 7", "customer", "Seeded shop customer 7 for harbor.", 3);
        save("customer-harbor-08", "shop customer 8", "customer", "Seeded shop customer 8 for harbor.", 4);
        save("customer-harbor-09", "shop customer 9", "customer", "Seeded shop customer 9 for harbor.", 5);
        save("customer-harbor-10", "shop customer 10", "customer", "Seeded shop customer 10 for harbor.", 1);
        save("customer-harbor-11", "shop customer 11", "customer", "Seeded shop customer 11 for harbor.", 2);
        save("customer-harbor-12", "shop customer 12", "customer", "Seeded shop customer 12 for harbor.", 3);
        save("customer-harbor-13", "shop customer 13", "customer", "Seeded shop customer 13 for harbor.", 4);
        save("customer-harbor-14", "shop customer 14", "customer", "Seeded shop customer 14 for harbor.", 5);
        save("customer-harbor-15", "shop customer 15", "customer", "Seeded shop customer 15 for harbor.", 1);
        save("customer-harbor-16", "shop customer 16", "customer", "Seeded shop customer 16 for harbor.", 2);
        save("customer-harbor-17", "shop customer 17", "customer", "Seeded shop customer 17 for harbor.", 3);
        save("customer-harbor-18", "shop customer 18", "customer", "Seeded shop customer 18 for harbor.", 4);
        save("customer-harbor-19", "shop customer 19", "customer", "Seeded shop customer 19 for harbor.", 5);
        save("customer-harbor-20", "shop customer 20", "customer", "Seeded shop customer 20 for harbor.", 1);
        save("customer-harbor-21", "shop customer 21", "customer", "Seeded shop customer 21 for harbor.", 2);
        save("customer-harbor-22", "shop customer 22", "customer", "Seeded shop customer 22 for harbor.", 3);
        save("customer-harbor-23", "shop customer 23", "customer", "Seeded shop customer 23 for harbor.", 4);
        save("customer-harbor-24", "shop customer 24", "customer", "Seeded shop customer 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new CustomerCommand(externalId, title, lane, detail, true, priority));
    }
}
