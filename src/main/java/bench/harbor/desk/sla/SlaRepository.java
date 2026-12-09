package bench.harbor.desk.sla;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SlaRepository extends JpaRepository<SlaEntity, Long> {
    Optional<SlaEntity> findByExternalId(String externalId);
    List<SlaEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
