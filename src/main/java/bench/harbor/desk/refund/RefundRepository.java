package bench.harbor.desk.refund;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RefundRepository extends JpaRepository<RefundEntity, Long> {
    Optional<RefundEntity> findByExternalId(String externalId);
    List<RefundEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
