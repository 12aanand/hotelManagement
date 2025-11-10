package School.ManagementSystem.TransportManagement.controller;

import School.ManagementSystem.Enums.RequestStatus;
import School.ManagementSystem.TransportManagement.dto.BusSummaryResponse;
import School.ManagementSystem.TransportManagement.dto.BusTransportRequest;
import School.ManagementSystem.TransportManagement.dto.BusTransportResponse;
import School.ManagementSystem.TransportManagement.service.BusTransportService;
import School.ManagementSystem.Validation.OnCreate;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bus-transport")
public class BusTransportController {

    @Autowired
    private BusTransportService busTransportService;

    @PostMapping("/save-details")
    public ResponseEntity<BusTransportResponse> createTransport(@Validated(OnCreate.class) @RequestBody BusTransportRequest request) {
        return ResponseEntity.ok(busTransportService.saveTransport(request));
    }

    @GetMapping("/fetchAll")
    public ResponseEntity<List<BusTransportResponse>> getAllTransports() {
        return ResponseEntity.ok(busTransportService.getAllTransports());
    }

    @GetMapping("/bus-summary-with-status")
    public ResponseEntity<BusSummaryResponse> getBusSummary() {
        return ResponseEntity.ok(busTransportService.getBusSummary());
    }


    // search endpoint by registration
    @GetMapping("/search-registration")
    public List<BusTransportResponse> searchByRegistration(@RequestParam("q") String query) {
        return busTransportService.searchByRegistration(query);
    }

    // search endpoint by BusId
    @GetMapping("/search-busID")
    public List<BusTransportResponse> searchByBusID(@RequestParam("q") String query) {
        return busTransportService.searchByBusID(query);
    }

    @GetMapping("/filter")
    public List<BusTransportResponse> getByStatus(@RequestParam RequestStatus status){
        return busTransportService.getByStatus(status);
    }

    @PutMapping("/update/{id}")
    public BusTransportResponse updateBus(@PathVariable Long id, @RequestBody BusTransportRequest request) {
        return busTransportService.updateTransport(id, request);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        busTransportService.deleteByIdBusTransport(id);
        return ResponseEntity.ok("Delete by id successfully");
    }
}
