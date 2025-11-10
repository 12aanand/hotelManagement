package School.ManagementSystem.TransferCertificate.service;

import School.ManagementSystem.TransferCertificate.entity.ParentEntity;
import School.ManagementSystem.TransferCertificate.repository.ParentEntityRep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParentService {

    @Autowired
    private ParentEntityRep parentRepository;

    public ParentEntity saveParent(ParentEntity parent) {
        return parentRepository.save(parent);
    }

    public ParentEntity getParentById(Long id) {
        return parentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parent not found with ID: " + id));
    }

    public List<ParentEntity> getAllParents() {
        return parentRepository.findAll();
    }
}
