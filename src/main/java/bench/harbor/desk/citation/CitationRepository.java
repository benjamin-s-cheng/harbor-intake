package bench.harbor.desk.citation;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CitationRepository extends JpaRepository<CitationEntity, Long> {
    Optional<CitationEntity> findByExternalId(String externalId);
    List<CitationEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
