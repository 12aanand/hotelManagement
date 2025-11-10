package School.ManagementSystem.TransportManagement.repository;

import School.ManagementSystem.Enums.RequestStatus;
import School.ManagementSystem.TransportManagement.entity.BusTransport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BusTransportRepository extends JpaRepository<BusTransport,Long> {


    // Count buses by status
    long countByStatus(RequestStatus status);

    // Sum capacity by status — return Long to avoid null issues
    @Query("SELECT SUM(t.capacity) FROM BusTransport t WHERE t.status = :status")
    Long sumCapacityByStatus(@Param("status") RequestStatus status);

    Optional<BusTransport> findByBusId(String busId);

    List<BusTransport> findByStatus(RequestStatus status);


    Optional<BusTransport> findByRegistration(String registration);

    // 🔍 For live search by partial registration
    @Query("SELECT b FROM BusTransport b WHERE LOWER(b.registration) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<BusTransport> searchByRegistration(@Param("query") String query);

    @Query("SELECT b FROM BusTransport b WHERE LOWER(b.busId) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<BusTransport> searchByBusId(@Param("query") String query);

}
