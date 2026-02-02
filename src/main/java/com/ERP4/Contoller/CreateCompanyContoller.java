package com.ERP4.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ERP4.APIResponse.ApiResponseForCreateCompany;
import com.ERP4.Entity.CompanyInfo;
import com.ERP4.Service.CreateCompanyService;

@RestController
@RequestMapping("/api/company")
public class CreateCompanyContoller {

	@Autowired
	private CreateCompanyService companyService;
	
	@PostMapping("/addCompany")
	public ApiResponseForCreateCompany addCompany(@RequestBody CompanyInfo companyinfo) {
		//companyService.createCompany(companyinfo);
		//return new ApiResponseForCreateCompany("Company Created Successfull !!", true);
		return  companyService.createCompany(companyinfo);
	}
	
	
}
