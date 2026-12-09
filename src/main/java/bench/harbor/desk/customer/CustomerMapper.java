package bench.harbor.desk.customer;

import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {
    public CustomerView toView(CustomerEntity row, String note) {
        return new CustomerView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
