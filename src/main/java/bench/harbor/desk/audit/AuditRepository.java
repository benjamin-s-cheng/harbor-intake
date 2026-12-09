package bench.harbor.desk.audit;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditRepository extends JpaRepository<AuditEntity, Long> {
    Optional<AuditEntity> findByExternalId(String externalId);
    List<AuditEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
