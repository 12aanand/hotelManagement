package School.ManagementSystem.VisitorManagement.service;

import School.ManagementSystem.Enums.RequestStatus;
import School.ManagementSystem.TransportManagement.entity.BusTransport;
import School.ManagementSystem.VisitorManagement.dto.VisitorRequest;
import School.ManagementSystem.VisitorManagement.dto.VisitorResponse;
import School.ManagementSystem.VisitorManagement.entiry.Visitor;
import School.ManagementSystem.VisitorManagement.repository.VisitorRepository;
import School.ManagementSystem.exceptionHandling.DuplicateFieldException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class VisitorService {

    @Autowired
    private VisitorRepository visitorRepository;

    // Save Visitor
    public Visitor saveVisitor(VisitorRequest request) {
        Visitor visitor = new Visitor();

        if(visitorRepository.findByContactNumber(request.getContactNumber()).isPresent()){
            throw new DuplicateFieldException("Contact number already exist: " + request.getContactNumber());
        }
        visitor.setVisitorName(request.getVisitorName());
        visitor.setContactNumber(request.getContactNumber());
        visitor.setPurposeOfVisit(request.getPurposeOfVisit());
        visitor.setPersonToMeet(request.getPersonToMeet());
        visitor.setCheckInDate(request.getCheckInDate());
        visitor.setCheckOutDate(request.getCheckOutDate());
        visitor.setIdProof(request.getIdProof());

        if(request.getCheckOutDate() == null){
            visitor.setStatus(RequestStatus.INCAMPUS);
        }
        else{
            visitor.setStatus(RequestStatus.OUTCAMPUS);
        }

        return visitorRepository.save(visitor);
    }

    // Get All Visitors (without idProof)
    public List<VisitorResponse> getAllVisitors() {
        return visitorRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

//    search by contact number
    public List<VisitorResponse> searchByContactNumber(String query) {
        List<Visitor> visitors = visitorRepository.searchByContactNumber(query);
        return visitors.stream()
                .map(this::mapToResponse)
                .toList();
    }

//    get visitors by list of ids
    public List<VisitorResponse> findByIds(List<Long> ids){
        List<Visitor> visitors = visitorRepository.findByIdIn(ids);
        return visitors.stream()
                .map(this::mapToResponse)
                .toList();
    }

//    filter by status
    public List<VisitorResponse> getByStatus(RequestStatus status){
        List<Visitor> visitors = visitorRepository.findByStatus(status);
        return visitors.stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Convert Entity to Response
    private VisitorResponse mapToResponse(Visitor visitor) {
        VisitorResponse response = new VisitorResponse();
        response.setId(visitor.getId());
        response.setVisitorName(visitor.getVisitorName());
        response.setContactNumber(visitor.getContactNumber());
        response.setPurposeOfVisit(visitor.getPurposeOfVisit());
        response.setPersonToMeet(visitor.getPersonToMeet());
        response.setCheckInDate(visitor.getCheckInDate());
        response.setCheckOutDate(visitor.getCheckOutDate());
        response.setStatus(visitor.getStatus());
        // no idProof here
        return response;
    }

    public void deleteById(Long id){
        Optional<Visitor> existing = Optional.ofNullable(visitorRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Visitor doest not exist with this id: " + id)));

        if(existing.isPresent()){
            visitorRepository.deleteById(id);
        }
    }


    public VisitorResponse updateVisitorDetails(Long id, VisitorRequest request) {

        Visitor existing = visitorRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Visitor details not found with this id: "+ id));


        //  Always check if registration already exists (even if same)
        if (request.getContactNumber()!= null) {
            Optional<Visitor> byContactNumber = visitorRepository.findByContactNumber(request.getContactNumber());
            if (byContactNumber.isPresent()) {
                throw new DuplicateFieldException("Contact number already exists: " + request.getContactNumber());
            }
            existing.setContactNumber(request.getContactNumber());
        }

        if(request.getVisitorName() != null){
            existing.setVisitorName(request.getVisitorName());
        }

        if(request.getCheckInDate() != null){
            existing.setCheckInDate(request.getCheckInDate());
        }

        if(request.getCheckOutDate() != null){
            existing.setCheckOutDate(request.getCheckOutDate());
        }

        if(request.getPurposeOfVisit() != null){
            existing.setPurposeOfVisit(request.getPurposeOfVisit());
        }

        if(request.getPersonToMeet() != null){
            existing.setPersonToMeet(request.getPersonToMeet());
        }

        if (request.getCheckOutDate() != null) {
            existing.setCheckOutDate(request.getCheckOutDate());
        }

//
        if(existing.getCheckOutDate() == null){
            existing.setStatus(RequestStatus.INCAMPUS);
        }
        else {
            existing.setStatus(RequestStatus.OUTCAMPUS);
        }

        Visitor updated = visitorRepository.save(existing);
        return mapToResponse(updated);

    }


}
