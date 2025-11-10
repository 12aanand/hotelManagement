package School.ManagementSystem.TransferCertificate.repository;

import School.ManagementSystem.TransferCertificate.entity.ParentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParentEntityRep extends JpaRepository<ParentEntity,Long> {
}
