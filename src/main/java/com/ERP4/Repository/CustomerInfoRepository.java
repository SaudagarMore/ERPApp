package com.ERP4.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ERP4.Entity.CustomerInfo;


@Repository
public interface CustomerInfoRepository extends JpaRepository<CustomerInfo, Integer> {
	
	Optional<CustomerInfo> findByEmail(String Email);
	Optional<CustomerInfo> findByGstNumber(String GSTNumber);
}
