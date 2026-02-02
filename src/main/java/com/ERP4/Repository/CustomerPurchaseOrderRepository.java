package com.ERP4.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.ERP4.Entity.CustomerPurchaseOrder;

@Repository
public interface CustomerPurchaseOrderRepository extends CrudRepository<CustomerPurchaseOrder, Long> {
}
