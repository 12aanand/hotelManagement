package School.ManagementSystem.VisitorManagement.controller;

import School.ManagementSystem.Enums.RequestStatus;
import School.ManagementSystem.Validation.OnCreate;
import School.ManagementSystem.Validation.OnUpdate;
import School.ManagementSystem.VisitorManagement.dto.VisitorRequest;
import School.ManagementSystem.VisitorManagement.dto.VisitorResponse;
import School.ManagementSystem.VisitorManagement.entiry.Visitor;
import School.ManagementSystem.VisitorManagement.service.VisitorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/visitors")
public class VisitorController {

    @Autowired
    private VisitorService visitorService;

    @PostMapping("/entry")
    public ResponseEntity<Visitor> createVisitor(@Validated(OnCreate.class) @RequestBody VisitorRequest request) {
        Visitor savedVisitor = visitorService.saveVisitor(request);
        return ResponseEntity.ok(savedVisitor);
    }

//    get all details from database
    @GetMapping("/fetchAll")
    public ResponseEntity<List<VisitorResponse>> getAllVisitors() {
        List<VisitorResponse> visitors = visitorService.getAllVisitors();
        return ResponseEntity.ok(visitors);
    }

//   search by contact number
    @GetMapping("/search/contact")
    public List<VisitorResponse> searchByContact(@RequestParam("mobile") String query) {
        return visitorService.searchByContactNumber(query);
    }

//    get visitor by list of ids like 1,2,3
    @GetMapping("/by-ids")
    public List<VisitorResponse> getVisitorsByIds(@RequestParam List<Long> ids){
        return visitorService.findByIds(ids);
    }

    @GetMapping("/filter")
    public List<VisitorResponse> getByStatus(@RequestParam RequestStatus status){
        return visitorService.getByStatus(status);
    }


    @PutMapping("/update/{id}")
    public VisitorResponse updateVisitor(@PathVariable Long id, @Validated(OnUpdate.class) @RequestBody VisitorRequest request){
        return visitorService.updateVisitorDetails(id,request);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteVisitorBYId(@PathVariable Long id){
        visitorService.deleteById(id);
        return ResponseEntity.ok("Deleted Visitor By Id "+ id);
    }

}
