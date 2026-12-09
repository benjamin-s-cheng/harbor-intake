package bench.harbor.desk.ticket;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TicketSeed implements CommandLineRunner {
    private final TicketService service;
    private final TicketRepository repository;

    public TicketSeed(TicketService service, TicketRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("ticket-harbor-01", "desk ticket 1", "ticket", "Seeded desk ticket 1 for harbor.", 2);
        save("ticket-harbor-02", "desk ticket 2", "ticket", "Seeded desk ticket 2 for harbor.", 3);
        save("ticket-harbor-03", "desk ticket 3", "ticket", "Seeded desk ticket 3 for harbor.", 4);
        save("ticket-harbor-04", "desk ticket 4", "ticket", "Seeded desk ticket 4 for harbor.", 5);
        save("ticket-harbor-05", "desk ticket 5", "ticket", "Seeded desk ticket 5 for harbor.", 1);
        save("ticket-harbor-06", "desk ticket 6", "ticket", "Seeded desk ticket 6 for harbor.", 2);
        save("ticket-harbor-07", "desk ticket 7", "ticket", "Seeded desk ticket 7 for harbor.", 3);
        save("ticket-harbor-08", "desk ticket 8", "ticket", "Seeded desk ticket 8 for harbor.", 4);
        save("ticket-harbor-09", "desk ticket 9", "ticket", "Seeded desk ticket 9 for harbor.", 5);
        save("ticket-harbor-10", "desk ticket 10", "ticket", "Seeded desk ticket 10 for harbor.", 1);
        save("ticket-harbor-11", "desk ticket 11", "ticket", "Seeded desk ticket 11 for harbor.", 2);
        save("ticket-harbor-12", "desk ticket 12", "ticket", "Seeded desk ticket 12 for harbor.", 3);
        save("ticket-harbor-13", "desk ticket 13", "ticket", "Seeded desk ticket 13 for harbor.", 4);
        save("ticket-harbor-14", "desk ticket 14", "ticket", "Seeded desk ticket 14 for harbor.", 5);
        save("ticket-harbor-15", "desk ticket 15", "ticket", "Seeded desk ticket 15 for harbor.", 1);
        save("ticket-harbor-16", "desk ticket 16", "ticket", "Seeded desk ticket 16 for harbor.", 2);
        save("ticket-harbor-17", "desk ticket 17", "ticket", "Seeded desk ticket 17 for harbor.", 3);
        save("ticket-harbor-18", "desk ticket 18", "ticket", "Seeded desk ticket 18 for harbor.", 4);
        save("ticket-harbor-19", "desk ticket 19", "ticket", "Seeded desk ticket 19 for harbor.", 5);
        save("ticket-harbor-20", "desk ticket 20", "ticket", "Seeded desk ticket 20 for harbor.", 1);
        save("ticket-harbor-21", "desk ticket 21", "ticket", "Seeded desk ticket 21 for harbor.", 2);
        save("ticket-harbor-22", "desk ticket 22", "ticket", "Seeded desk ticket 22 for harbor.", 3);
        save("ticket-harbor-23", "desk ticket 23", "ticket", "Seeded desk ticket 23 for harbor.", 4);
        save("ticket-harbor-24", "desk ticket 24", "ticket", "Seeded desk ticket 24 for harbor.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new TicketCommand(externalId, title, lane, detail, true, priority));
    }
}
