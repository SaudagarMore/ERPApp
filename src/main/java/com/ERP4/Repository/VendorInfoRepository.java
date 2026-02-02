package com.ERP4.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ERP4.Entity.VendorInfo;

@Repository
public interface VendorInfoRepository extends JpaRepository<VendorInfo, Long>{

	
	Optional<VendorInfo> findByEmail(String Email);
	Optional<VendorInfo> findByGstNumber(String GSTNumber);
	Optional<VendorInfo> findByVendorId(Integer vendorId);
}
