package com.ERP4.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ERP4.Entity.ProductionList;
import com.ERP4.Entity.ProductionOrder;
import com.ERP4.Repository.ProductionOrderRepository;

@Service
public class CreateProductionOrderService {

    @Autowired
    private ProductionOrderRepository productionOrderRepository;

    // Create Production Order
    public ProductionOrder createProductionOrder(ProductionOrder order) {

        // Set default status
        order.setStatus("Production order created");

        // IMPORTANT: Set parent reference for each ProductionList item
        if (order.getList() != null) {
            for (ProductionList item : order.getList()) {
                item.setProd(order);
            }
        }

        // Save parent + child because cascade = ALL
        return productionOrderRepository.save(order);
    }

    // Get all orders
    public List<ProductionOrder> getAllProductionOrders() {
        return productionOrderRepository.findAll();
    }

    // Get by ID
    public ProductionOrder getProductionOrderById(Long id) {
        return productionOrderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Production Order not found"));
    }

    // Update order
    public ProductionOrder updateProductionOrder(Long id, ProductionOrder updatedOrder) {

        ProductionOrder existing = productionOrderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Production Order not found"));

        existing.setFGName(updatedOrder.getFGName());
        existing.setCustomerName(updatedOrder.getCustomerName());
        existing.setProductionMachine(updatedOrder.getProductionMachine());
        existing.setCompletionWarehouse(updatedOrder.getCompletionWarehouse());
        existing.setAssemblyRequired(updatedOrder.getAssemblyRequired());
        existing.setStatus(updatedOrder.getStatus());

        // Clear old list & add updated list
        existing.getList().clear();

        if (updatedOrder.getList() != null) {
            for (ProductionList item : updatedOrder.getList()) {
                item.setProd(existing);   // assign parent
                existing.getList().add(item);
            }
        }

        return productionOrderRepository.save(existing);
    }

    // Delete order
    public void deleteProductionOrder(Long id) {
        productionOrderRepository.deleteById(id);
    }
}