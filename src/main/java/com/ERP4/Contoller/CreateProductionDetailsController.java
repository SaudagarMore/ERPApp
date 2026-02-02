package com.ERP4.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ERP4.APIResponse.ApiResponseForCreateProductionDetails;
import com.ERP4.Entity.ProductionDetails;
import com.ERP4.Service.CreateProductionDetailsService;

@RestController
@RequestMapping("/api/productiondetails")
public class CreateProductionDetailsController {

	@Autowired
	 private CreateProductionDetailsService productiondetailsService;
	 
	@PostMapping("/save")
	public ResponseEntity<ApiResponseForCreateProductionDetails> createProdDetails(@RequestBody ProductionDetails details) {
		
		ApiResponseForCreateProductionDetails response= productiondetailsService.saveProduDetails(details);
		
		  // Choose HTTP status based on success / failure
        if ("SUCCESS".equalsIgnoreCase(response.getStatus())) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
		
	}
	
}
