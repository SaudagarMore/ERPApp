package com.ERP4.Service;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ERP4.APIResponse.ApiRepsonseForCreateCustomerPO;
import com.ERP4.DTO.CustomerPODTO;
import com.ERP4.DTO.CustomerPOItemsDTO;
import com.ERP4.Entity.CustoPOItems;
import com.ERP4.Entity.CustomerInfo;
import com.ERP4.Entity.CustomerPO;
import com.ERP4.Entity.CustomerPurchaseOrder;
import com.ERP4.Repository.CustomerPOItemsRepository;
//import com.ERP4.Repository.CustomerPORepository;
import com.ERP4.Repository.CustomerPurchaseOrderRepository;

@Service
public class CreateCustomerPOService {

	@Autowired
	public CustomerPurchaseOrderRepository cpoRepo;
	
	@Autowired
	public CustomerPOItemsRepository cpoitemsRepo;
	
	public ApiRepsonseForCreateCustomerPO <?> createCustPO(CustomerPODTO dto){
		try {
			//create object to set the values
			CustomerPurchaseOrder cpo= new CustomerPurchaseOrder();
			cpo.setCustomerId(dto.getCustomerId());
			cpo.setOrderDate(dto.getOrderDate());
			cpo.setExpectedDelivery(dto.getExpectedDelivery());
			cpo.setStatus(dto.getStatus());
			cpo.setTotalAmount(dto.getTotalAmount());
			cpo.setRemarks(dto.getRemarks());
			
			for(CustoPOItems itemsList: dto.getItems()) {
				//create object to set the values
				CustoPOItems citems = new CustoPOItems();
				citems.setProductId(itemsList.getProductId());
				citems.setQuantity(itemsList.getQuantity());
				citems.setUnitPrice(itemsList.getUnitPrice());
			}
			
			cpo.setItems(dto.getItems());

			CustomerPurchaseOrder saveCPo= cpoRepo.save(cpo);
			
			}catch(Exception e){
				
				
			
			}
		
		
		return null;
	}
	
	
}
