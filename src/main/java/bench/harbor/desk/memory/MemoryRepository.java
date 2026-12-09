package bench.harbor.desk.memory;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemoryRepository extends JpaRepository<MemoryEntity, Long> {
    Optional<MemoryEntity> findByExternalId(String externalId);
    List<MemoryEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
