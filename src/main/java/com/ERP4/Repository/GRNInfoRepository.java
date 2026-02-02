package com.ERP4.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ERP4.Entity.GRNInfo;

@Repository
public interface GRNInfoRepository extends JpaRepository<GRNInfo, Integer> {

	GRNInfo findByGrnId(String grnId);

	

}
