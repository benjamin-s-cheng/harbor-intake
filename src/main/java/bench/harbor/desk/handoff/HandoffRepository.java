package bench.harbor.desk.handoff;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HandoffRepository extends JpaRepository<HandoffEntity, Long> {
    Optional<HandoffEntity> findByExternalId(String externalId);
    List<HandoffEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
