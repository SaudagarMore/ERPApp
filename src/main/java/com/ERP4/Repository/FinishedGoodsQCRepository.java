package com.ERP4.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ERP4.Entity.FinishedGoodsQC;

@Repository
public interface FinishedGoodsQCRepository  extends JpaRepository<FinishedGoodsQC, Long>{

}
