package com.ERP4.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ERP4.Entity.CustoPOItems;

@Repository
public interface CustomerPOItemsRepository extends JpaRepository<CustoPOItems, Long> {

}
