package bench.harbor.desk.invoice;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<InvoiceEntity, Long> {
    Optional<InvoiceEntity> findByExternalId(String externalId);
    List<InvoiceEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
