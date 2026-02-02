package com.ERP4.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ERP4.APIResponse.ApiResponseForCreateProductionOrder;
import com.ERP4.Entity.ProductionOrder;
import com.ERP4.Service.CreateProductionOrderService;

@RestController
@RequestMapping("/api/production-order")
public class CreateProductionOrderController {

	@Autowired
    private CreateProductionOrderService productionOrderService;

    // Create
    @PostMapping("/create")
    public ResponseEntity<ApiResponseForCreateProductionOrder> createProductionOrder(
            @RequestBody ProductionOrder productionOrder) {

        ProductionOrder saved = productionOrderService.createProductionOrder(productionOrder);

        return ResponseEntity.ok(
                new ApiResponseForCreateProductionOrder("SUCCESS", "Production Order Created", saved)
        );
    }
}
