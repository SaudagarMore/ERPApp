package com.ERP4.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ERP4.APIResponse.ApiRepsonseForCreateCustomerPO;
import com.ERP4.Entity.CustomerPO;
import com.ERP4.Service.CreateCustomerPOService;

@RestController
@RequestMapping("/api/CustomerPO")
public class CreateCustomerPOController {
	
    @Autowired
	public CreateCustomerPOService custPOService;
    
    //@PostMapping("/addCustomerPO")
//    public ApiRepsonseForCreateCustomerPO createCustomerPO(@RequestBody CustomerPO custPO) {
//    	custPOService.createCustomerPO(custPO);
//    	
//    	 return new ApiRepsonseForCreateCustomerPO("Customer purchase Order is created succesefull!!", true);
//    
   // }
    
  
	
}
