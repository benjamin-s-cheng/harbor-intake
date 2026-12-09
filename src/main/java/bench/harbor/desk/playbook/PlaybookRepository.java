package bench.harbor.desk.playbook;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlaybookRepository extends JpaRepository<PlaybookEntity, Long> {
    Optional<PlaybookEntity> findByExternalId(String externalId);
    List<PlaybookEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
