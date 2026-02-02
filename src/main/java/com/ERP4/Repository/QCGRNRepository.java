package com.ERP4.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.ERP4.Entity.QCGrn;

@Service
public interface QCGRNRepository extends JpaRepository<QCGrn, Integer> {

	

	boolean existsByGrnId(String grnId);

}
