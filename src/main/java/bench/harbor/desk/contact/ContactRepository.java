package bench.harbor.desk.contact;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<ContactEntity, Long> {
    Optional<ContactEntity> findByExternalId(String externalId);
    List<ContactEntity> findByOpenItemTrueOrderByPriorityDesc();
    long countByOpenItemTrue();
}
