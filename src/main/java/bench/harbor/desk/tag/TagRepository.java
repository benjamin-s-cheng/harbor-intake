package bench.harbor.desk.tag;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TagRepository extends JpaRepository<TagEntity, Long> {
    Optional<TagEntity> findByExternalId(String externalId);
    List<TagEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
