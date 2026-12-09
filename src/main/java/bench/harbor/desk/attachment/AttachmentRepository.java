package bench.harbor.desk.attachment;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttachmentRepository extends JpaRepository<AttachmentEntity, Long> {
    Optional<AttachmentEntity> findByExternalId(String externalId);
    List<AttachmentEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
