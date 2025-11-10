package School.ManagementSystem.VisitorManagement.repository;

import School.ManagementSystem.Enums.RequestStatus;
import School.ManagementSystem.VisitorManagement.entiry.Visitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VisitorRepository extends JpaRepository<Visitor,Long> {

     Optional<Visitor> findByContactNumber(String contactNumber);

     @Query("""
    SELECT v 
    FROM Visitor v 
    WHERE LOWER(TRIM(v.contactNumber)) LIKE LOWER(CONCAT('%', TRIM(:query), '%'))
""")
     List<Visitor> searchByContactNumber(@Param("query") String query);

     List<Visitor> findByIdIn(List<Long> ids);

     List<Visitor> findByStatus(RequestStatus status);


}
