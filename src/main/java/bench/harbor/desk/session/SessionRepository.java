package bench.harbor.desk.session;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepository extends JpaRepository<SessionEntity, Long> {
    Optional<SessionEntity> findByExternalId(String externalId);
    List<SessionEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
