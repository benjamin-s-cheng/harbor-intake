package bench.harbor.desk.comment;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<CommentEntity, Long> {
    Optional<CommentEntity> findByExternalId(String externalId);
    List<CommentEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
