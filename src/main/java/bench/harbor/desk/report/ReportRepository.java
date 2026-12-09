package bench.harbor.desk.report;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepository extends JpaRepository<ReportEntity, Long> {
    Optional<ReportEntity> findByExternalId(String externalId);
    List<ReportEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
