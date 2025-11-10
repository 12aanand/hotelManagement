package School.ManagementSystem.TransferCertificate.controller;

import School.ManagementSystem.TransferCertificate.DTO.TransferCertificateCreateDTO;
import School.ManagementSystem.TransferCertificate.DTO.TransferCertificateResponseDTO;
import School.ManagementSystem.TransferCertificate.entity.TransferCertificate;
import School.ManagementSystem.TransferCertificate.repository.TransferCertificateRepo;
import School.ManagementSystem.TransferCertificate.service.TransferCertificateService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tc")
public class TransferCertificateController {

    @Autowired
    private TransferCertificateService tcService;

    @Autowired
    private TransferCertificateRepo repo;

    @PostMapping
    public ResponseEntity<TransferCertificateResponseDTO> create(@Valid @RequestBody TransferCertificateCreateDTO createDTO) {
        TransferCertificateResponseDTO resp = tcService.create(createDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    @DeleteMapping("deleteAll")
    public void delete(){
        repo.deleteAll();
    }



}
