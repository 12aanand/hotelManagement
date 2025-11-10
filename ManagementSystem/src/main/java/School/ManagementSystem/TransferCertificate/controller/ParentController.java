package School.ManagementSystem.TransferCertificate.controller;

import School.ManagementSystem.TransferCertificate.entity.ParentEntity;
import School.ManagementSystem.TransferCertificate.repository.ParentEntityRep;
import School.ManagementSystem.TransferCertificate.service.ParentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parents")
public class ParentController {

    @Autowired
    private ParentService parentService;

    @Autowired
    private ParentEntityRep parentEntityRep;

    @PostMapping
    public ParentEntity createParent(@RequestBody ParentEntity parentEntity) {
        return parentService.saveParent(parentEntity);
    }

    @GetMapping
    public List<ParentEntity> getAllParents() {
        return parentService.getAllParents();
    }

    @GetMapping("/{id}")
    public ParentEntity getParentById(@PathVariable Long id) {
        return parentService.getParentById(id);
    }

    @DeleteMapping("/deleteALl")
    public void deleteALl(){
        parentEntityRep.deleteAll();
    }
}
