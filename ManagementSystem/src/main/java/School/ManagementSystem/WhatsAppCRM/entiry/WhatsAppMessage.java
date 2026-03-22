package School.ManagementSystem.WhatsAppCRM.entiry;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "whatsapp_messages")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WhatsAppMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "message_id", unique = true)
    private String messageId;

    @Column(name = "from_number", nullable = false)
    private String fromNumber;

    @Column(name = "to_number")
    private String toNumber;

    @Column(name = "message_type")
    private String messageType; // text, image, video, document, audio

    @Column(name = "message_body", columnDefinition = "TEXT")
    private String messageBody;

    @Column(name = "media_id")
    private String mediaId;

    @Column(name = "media_url")
    private String mediaUrl;

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;

    @Transient // Not persisted to database, generated on retrieval
    private String mapUrl;

    @Column(name = "timestamp")
    private Long timestamp;

    @Column(name = "direction")
    private String direction; // INBOUND or OUTBOUND

    @Column(name = "status")
    private String status; // sent, delivered, read, failed

    @Column(name = "contact_name")
    private String contactName;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}