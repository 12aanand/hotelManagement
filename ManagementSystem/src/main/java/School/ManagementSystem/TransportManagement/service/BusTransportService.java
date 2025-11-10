package School.ManagementSystem.TransportManagement.service;

import School.ManagementSystem.Enums.RequestStatus;
import School.ManagementSystem.TransportManagement.dto.BusSummaryResponse;
import School.ManagementSystem.TransportManagement.dto.BusTransportRequest;
import School.ManagementSystem.TransportManagement.dto.BusTransportResponse;
import School.ManagementSystem.TransportManagement.entity.BusTransport;
import School.ManagementSystem.TransportManagement.repository.BusTransportRepository;
import School.ManagementSystem.exceptionHandling.DuplicateFieldException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class BusTransportService {

    @Autowired
    private BusTransportRepository busTransportRepository;


    public BusTransportResponse saveTransport(BusTransportRequest request) {
        BusTransport transport = new BusTransport();

        if(busTransportRepository.findByBusId(request.getBusId()).isPresent()){
            throw new DuplicateFieldException("Bus number already exist: "+request.getBusId());
        }

        if(busTransportRepository.findByRegistration(request.getRegistration()).isPresent()){
            throw new DuplicateFieldException("Registration number does not allow duplication: "+ request.getBusId());
        }
        transport.setBusId(request.getBusId());
        transport.setRegistration(request.getRegistration());
        transport.setRoute(request.getRoute());
        transport.setDriverName(request.getDriverName());
        transport.setCapacity(request.getCapacity());
        transport.setStatus(request.getStatus());
        transport = busTransportRepository.save(transport);

        return mapToResponse(transport);
    }

    public List<BusTransportResponse> getAllTransports() {
        return busTransportRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public BusTransportResponse updateTransport(Long id, BusTransportRequest request) {
        BusTransport existing = busTransportRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Bus not found with ID: " + id));

        // 🟢 Always check if busNumber already exists (even if same as current)
        if (request.getBusId() != null) {
            Optional<BusTransport> byBusNumber = busTransportRepository.findByBusId(request.getBusId());
            if (byBusNumber.isPresent()) {
                throw new DuplicateFieldException("Bus number already exists: " + request.getBusId());
            }
            existing.setBusId(request.getBusId());
        }

        // 🟢 Always check if registration already exists (even if same)
        if (request.getRegistration() != null) {
            Optional<BusTransport> byRegistration = busTransportRepository.findByRegistration(request.getRegistration());
            if (byRegistration.isPresent()) {
                throw new DuplicateFieldException("Registration number already exists: " + request.getRegistration());
            }
            existing.setRegistration(request.getRegistration());
        }

        if (request.getRoute() != null) {
            existing.setRoute(request.getRoute());
        }

        if (request.getDriverName() != null) {
            existing.setDriverName(request.getDriverName());
        }

        if ( request.getCapacity() > 0) {
            existing.setCapacity(request.getCapacity());
        }

        if (request.getStatus() != null) {
            existing.setStatus(request.getStatus());
        }

        // Save and return updated record
        BusTransport updated = busTransportRepository.save(existing);
        return mapToResponse(updated);
    }



    public BusSummaryResponse getBusSummary() {
        // Count buses by status
        long activeCount = busTransportRepository.countByStatus(RequestStatus.ACTIVE);
        long maintenanceCount = busTransportRepository.countByStatus(RequestStatus.MAINTENANCE);

        // Sum capacities — handle nulls safely
        Long activeCapacityLong = busTransportRepository.sumCapacityByStatus(RequestStatus.ACTIVE);
        Long maintenanceCapacityLong = busTransportRepository.sumCapacityByStatus(RequestStatus.MAINTENANCE);

        int activeCapacity = activeCapacityLong != null ? activeCapacityLong.intValue() : 0;
        int maintenanceCapacity = maintenanceCapacityLong != null ? maintenanceCapacityLong.intValue() : 0;

        int totalCapacity = activeCapacity + maintenanceCapacity;

        return new BusSummaryResponse(
                activeCount,
                maintenanceCount,
                activeCapacity,
                maintenanceCapacity,
                totalCapacity
        );
    }

    //   search by partial registration
    public List<BusTransportResponse> searchByBusID(String query) {
        List<BusTransport> transports = busTransportRepository.searchByBusId(query);
        return transports.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    //   search by partial BusID
    public List<BusTransportResponse> searchByRegistration(String query) {
        List<BusTransport> transports = busTransportRepository.searchByRegistration(query);
        return transports.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

//    filter by status ACTIVE MAINTENANCE and INACTIVE
    public List<BusTransportResponse> getByStatus(RequestStatus status) {
        List<BusTransport> transports = busTransportRepository.findByStatus(status);
        return transports.stream()
                .map(this::mapToResponse)
                .toList();
    }

    private BusTransportResponse mapToResponse(BusTransport transport) {
        BusTransportResponse response = new BusTransportResponse();
        response.setId(transport.getId());
        response.setBusId(transport.getBusId());
        response.setRegistration(transport.getRegistration());
        response.setRoute(transport.getRoute());
        response.setDriverName(transport.getDriverName());
        response.setCapacity(transport.getCapacity());
        response.setStatus(transport.getStatus()); // ✅ map status
        return response;
    }


    public void deleteByIdBusTransport(Long id) {

        Optional<BusTransport> existing = Optional.ofNullable(busTransportRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Bus details not found with this id: " + id)));

        if(existing.isPresent()){
            busTransportRepository.deleteById(id);
        }

    }
}
