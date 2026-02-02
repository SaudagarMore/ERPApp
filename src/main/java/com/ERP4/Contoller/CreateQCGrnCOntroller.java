package com.ERP4.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ERP4.DTO.QCGrnResponseDTO;
import com.ERP4.Entity.QCGrn;
import com.ERP4.Service.CreateQCGRNService;

@RestController
@RequestMapping("/api/QCGRN")
public class CreateQCGrnCOntroller {

	@Autowired
	private CreateQCGRNService qcservice;
	
	@PostMapping("/createQCGrn")
	public ResponseEntity<?> setQCGRN(@RequestBody  QCGrnResponseDTO dto) {
		 QCGrn result = qcservice.createQCGRN(dto); //use instance, not class
	        return ResponseEntity.ok(result);
		
	}
}
