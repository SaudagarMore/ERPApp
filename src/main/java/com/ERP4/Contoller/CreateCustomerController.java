package com.ERP4.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ERP4.APIResponse.ApiResponseForCreateCustomer;
import com.ERP4.Entity.CustomerInfo;
import com.ERP4.Service.CreateCustomerService;

@RestController	
@RequestMapping("/api/Customer")
public class CreateCustomerController {

	@Autowired
	public CreateCustomerService custService;
	
	@PostMapping("/addCustomer")
	public ApiResponseForCreateCustomer addCustomer(@RequestBody CustomerInfo custInfo) {
		//custService.createCustomer(custInfo);
		//return new ApiResponseForCreateCustomer("Customer created Successfull!!","success", custInfo);
		return(custService.createCustomer(custInfo));
	}
	
}
