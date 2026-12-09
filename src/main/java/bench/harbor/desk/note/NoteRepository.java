package bench.harbor.desk.note;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository extends JpaRepository<NoteEntity, Long> {
    Optional<NoteEntity> findByExternalId(String externalId);
    List<NoteEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
