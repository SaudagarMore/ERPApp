package com.ERP4.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ERP4.Entity.ProductionOrder;
import java.util.List;


public interface ProductionOrderRepository extends JpaRepository<ProductionOrder, Long> {

	Optional<ProductionOrder> findById(String productionOrderId);

	
	  
}
