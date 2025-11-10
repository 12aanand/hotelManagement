package School.ManagementSystem.TransferCertificate.repository;

import School.ManagementSystem.TransferCertificate.entity.TransferCertificate;
import com.fasterxml.jackson.annotation.OptBoolean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TransferCertificateRepo extends JpaRepository<TransferCertificate,Long> {
    Optional<TransferCertificate> findByStudentId(Long studentId);
}
