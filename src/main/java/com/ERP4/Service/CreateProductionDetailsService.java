package com.ERP4.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ERP4.APIResponse.ApiResponseForCreateProductionDetails;
import com.ERP4.Entity.ProductionDetails;
import com.ERP4.Entity.ProductionOrder;
import com.ERP4.Repository.ProductionOrderRepository;
import com.ERP4.Repository.productionDetailsRepository;

@Service
public class CreateProductionDetailsService {

	@Autowired
	private productionDetailsRepository detailsrepo;
	
	@Autowired
	private ProductionOrderRepository  orderRepo;
	
	
	public ApiResponseForCreateProductionDetails saveProduDetails(ProductionDetails details) {
		
		ApiResponseForCreateProductionDetails response = new ApiResponseForCreateProductionDetails();
		
		// 1. Fetch Production Order
		ProductionOrder order = orderRepo.findById(details.getProductionOrderId())
				.orElseThrow(()-> new RuntimeException ("Production order not found!!"));
		
		// 2. Validate status
        if (!"Production order created".equalsIgnoreCase(order.getStatus())) {
            response.setStatus("FAILED");
            response.setMessage("Production details cannot be saved. " +
                    "Order status is: " + order.getStatus());
            return response;
        }

        // 3. Save Production Details
        detailsrepo.save(details);

        // 4. Update order status
        order.setStatus("Production completed");
        orderRepo.save(order);

        // 5. Build Response
        response.setStatus("SUCCESS");
        response.setMessage("Production Details saved and Status updated to 'Production completed'");

        return response;
    }
}
		
	