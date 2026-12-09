package bench.harbor.desk.receipt;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReceiptRepository extends JpaRepository<ReceiptEntity, Long> {
    Optional<ReceiptEntity> findByExternalId(String externalId);
    List<ReceiptEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
