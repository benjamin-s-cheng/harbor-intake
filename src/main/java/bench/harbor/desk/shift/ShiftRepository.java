package bench.harbor.desk.shift;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShiftRepository extends JpaRepository<ShiftEntity, Long> {
    Optional<ShiftEntity> findByExternalId(String externalId);
    List<ShiftEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
