package School.ManagementSystem.WhatsAppCRM.repository;

import School.ManagementSystem.WhatsAppCRM.entiry.WhatsAppContact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface WhatsAppContactRepository extends JpaRepository<WhatsAppContact, Long> {
    Optional<WhatsAppContact> findByPhoneNumber(String phoneNumber);
    List<WhatsAppContact> findByIsActiveTrueOrderByLastMessageAtDesc();
    List<WhatsAppContact> findByContactNameContainingIgnoreCaseOrProfileNameContainingIgnoreCase(
            String contactName, String profileName);
}