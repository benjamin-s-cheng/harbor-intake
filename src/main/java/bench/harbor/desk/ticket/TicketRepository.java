package bench.harbor.desk.ticket;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<TicketEntity, Long> {
    Optional<TicketEntity> findByExternalId(String externalId);
    List<TicketEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
