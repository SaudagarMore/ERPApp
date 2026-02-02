package com.ERP4.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ERP4.APIResponse.ApiResponseForCreateQualityDetails;
import com.ERP4.Entity.QCDetails;
import com.ERP4.Service.CreateQCDetailsService;


@RestController
@RequestMapping("/api/qualitydetails")
public class CreateQualityDetailsController {

	@Autowired
	private CreateQCDetailsService qcservice;
	
	@PostMapping("/saveQC")
	public ApiResponseForCreateQualityDetails saveQcdetails(@RequestBody QCDetails details) {
		
		//ApiResponseForCreateQualityDetails  resp = qcservice.saveQualityDetails(details);
		return qcservice.saveQualityDetails(details);
		  
		// Choose HTTP status based on success / failure
//        if ("SUCCESS".equalsIgnoreCase(resp.getStatus())) {
//            return ResponseEntity.ok(resp);
//        } else {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resp);
//        }
		
        
//        
	}
}
