package com.ERP4.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ERP4.Entity.VendorPO;

@Repository
public interface VendorPORepository extends JpaRepository<VendorPO, Integer>{
	
	VendorPO findByvendorPOId (Integer id);

}
