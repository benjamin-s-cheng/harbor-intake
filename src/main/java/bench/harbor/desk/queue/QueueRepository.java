package bench.harbor.desk.queue;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QueueRepository extends JpaRepository<QueueEntity, Long> {
    Optional<QueueEntity> findByExternalId(String externalId);
    List<QueueEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
