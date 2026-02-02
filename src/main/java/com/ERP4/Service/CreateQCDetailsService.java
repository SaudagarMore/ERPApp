package com.ERP4.Service;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ERP4.APIResponse.ApiResponseForCreateQualityDetails;
import com.ERP4.Entity.ProductionDetails;
import com.ERP4.Entity.ProductionOrder;
import com.ERP4.Entity.QCDetails;
import com.ERP4.Repository.ProductionOrderRepository;
import com.ERP4.Repository.QCDetailsRepository;
import com.ERP4.Repository.productionDetailsRepository;

@Service
public class CreateQCDetailsService {

	@Autowired
	QCDetailsRepository qcrepo;
	
	@Autowired
	private ProductionOrderRepository orderRepo;
	

	public ApiResponseForCreateQualityDetails saveQualityDetails(QCDetails qcdetails) {

	    // Step 1: Check if production order exists
	    Optional<ProductionOrder> optionalOrder =
	            orderRepo.findById(qcdetails.getProductionOrderId());

	    if (optionalOrder.isEmpty()) {
	        return new ApiResponseForCreateQualityDetails(
	                "FAILED",
	                "Production Order not found: " + qcdetails.getProductionOrderId()
	        );
	    }

	    ProductionOrder order = optionalOrder.get();

	    // Step 2: Check if production is completed
	    if (!order.getStatus().equalsIgnoreCase("Production Completed")) {
	        return new ApiResponseForCreateQualityDetails(
	                "FAILED",
	                "QC cannot be done because production is not completed."
	        );
	    }

	    // Step 3: Set QC date
	    qcdetails.setQcDate(LocalDate.now());

	    // Step 4: Save QC record
	    qcrepo.save(qcdetails);

	    // Step 5: Response
	    return new ApiResponseForCreateQualityDetails(
	            "SUCCESS",
	            "QC Details saved successfully!"
	    );
	}

}
