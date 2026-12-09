package bench.harbor.desk.attachment;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "attachment_row")
public class AttachmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 80)
    private String externalId;
    @Column(nullable = false, length = 180)
    private String title;
    @Column(nullable = false, length = 80)
    private String lane;
    @Column(length = 2000)
    private String detail;
    @Column(nullable = false)
    private boolean openItem;
    @Column(nullable = false)
    private int priority;
    @Column(nullable = false)
    private Instant updatedAt;

    public Long getId() { return id; }
    public String getExternalId() { return externalId; }
    public void setExternalId(String externalId) { this.externalId = externalId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getLane() { return lane; }
    public void setLane(String lane) { this.lane = lane; }
    public String getDetail() { return detail; }
    public void setDetail(String detail) { this.detail = detail; }
    public boolean getOpenItem() { return openItem; }
    public void setOpenItem(boolean openItem) { this.openItem = openItem; }
    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
