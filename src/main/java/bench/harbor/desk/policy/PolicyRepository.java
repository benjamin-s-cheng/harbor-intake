package bench.harbor.desk.policy;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyRepository extends JpaRepository<PolicyEntity, Long> {
    Optional<PolicyEntity> findByExternalId(String externalId);
    List<PolicyEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
