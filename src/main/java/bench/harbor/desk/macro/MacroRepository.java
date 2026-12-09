package bench.harbor.desk.macro;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MacroRepository extends JpaRepository<MacroEntity, Long> {
    Optional<MacroEntity> findByExternalId(String externalId);
    List<MacroEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
