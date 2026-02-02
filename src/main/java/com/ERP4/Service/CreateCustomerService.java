package com.ERP4.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ERP4.APIResponse.ApiResponseForCreateCustomer;
import com.ERP4.Entity.CustomerInfo;
import com.ERP4.Repository.CustomerInfoRepository;

@Service
public class CreateCustomerService {

	@Autowired
	private CustomerInfoRepository CustomerRepo;
	
	
 public ApiResponseForCreateCustomer createCustomer(CustomerInfo custInfo) {
	
	Optional<CustomerInfo> emailExists = CustomerRepo.findByEmail(custInfo.getEmail());
	if(emailExists.isPresent()) {
		return new ApiResponseForCreateCustomer("Email already existed","success", null);
	}
	
	Optional<CustomerInfo> existbyGST = CustomerRepo.findByGstNumber(custInfo.getGstNumber());
	if(existbyGST.isPresent()) {
		return new ApiResponseForCreateCustomer("GST already existed","success",null);
	}
	
	CustomerRepo.save(custInfo);
	return new ApiResponseForCreateCustomer("Customer created successfull!!","success", custInfo);
	
}
}
