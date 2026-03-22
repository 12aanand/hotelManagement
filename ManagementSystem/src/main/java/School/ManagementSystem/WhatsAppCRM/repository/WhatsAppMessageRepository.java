package School.ManagementSystem.WhatsAppCRM.repository;


import School.ManagementSystem.WhatsAppCRM.entiry.WhatsAppMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface WhatsAppMessageRepository extends JpaRepository<WhatsAppMessage, Long> {
    Optional<WhatsAppMessage> findByMessageId(String messageId);
    List<WhatsAppMessage> findByFromNumberOrderByCreatedAtDesc(String fromNumber);
    List<WhatsAppMessage> findByDirectionOrderByCreatedAtDesc(String direction);
    List<WhatsAppMessage> findTop50ByOrderByCreatedAtDesc();
}
