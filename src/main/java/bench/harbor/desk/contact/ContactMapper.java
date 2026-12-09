package bench.harbor.desk.contact;

import org.springframework.stereotype.Component;

@Component
public class ContactMapper {
    public ContactView toView(ContactEntity row, String note) {
        return new ContactView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
