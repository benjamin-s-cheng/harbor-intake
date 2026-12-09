package bench.harbor.desk.draft;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DraftRepository extends JpaRepository<DraftEntity, Long> {
    Optional<DraftEntity> findByExternalId(String externalId);
    List<DraftEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
