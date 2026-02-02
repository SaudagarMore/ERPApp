package com.ERP4.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ERP4.Entity.QCDetails;

@Repository
public interface QCDetailsRepository extends JpaRepository<QCDetails, Long> {

	
	
}
