package bench.harbor.desk.webhook;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WebhookRepository extends JpaRepository<WebhookEntity, Long> {
    Optional<WebhookEntity> findByExternalId(String externalId);
    List<WebhookEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
