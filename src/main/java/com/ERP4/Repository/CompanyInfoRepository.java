package com.ERP4.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ERP4.Entity.CompanyInfo;

@Repository
public interface CompanyInfoRepository extends JpaRepository<CompanyInfo, Integer> 
{

	Optional<CompanyInfo> findByEmail(String Email);
	Optional<CompanyInfo> findByGstNumber(String GSTNumber);
}
