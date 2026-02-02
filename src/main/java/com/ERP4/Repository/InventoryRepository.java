package com.ERP4.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ERP4.Entity.GRNInfo;
import com.ERP4.Entity.InventoryMaterials;

@Repository
public interface InventoryRepository extends JpaRepository<InventoryMaterials, Long> {

	

	
	
}
