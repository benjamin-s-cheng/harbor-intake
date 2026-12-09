package bench.harbor.desk.outage;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OutageRepository extends JpaRepository<OutageEntity, Long> {
    Optional<OutageEntity> findByExternalId(String externalId);
    List<OutageEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
