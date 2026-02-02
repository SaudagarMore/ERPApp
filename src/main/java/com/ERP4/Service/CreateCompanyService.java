package com.ERP4.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ERP4.APIResponse.ApiResponseForCreateCompany;
import com.ERP4.EmailSMTP.EmailService;
import com.ERP4.Entity.CompanyInfo;
import com.ERP4.Repository.CompanyInfoRepository;


@Service
public class CreateCompanyService {

	@Autowired
	private CompanyInfoRepository companyRepo;
	
	@Autowired
	private EmailService emailService;
	
	
	public ApiResponseForCreateCompany createCompany(CompanyInfo companyInfo) {
		//Email must be unique.
		Optional<CompanyInfo> existbyEmail = companyRepo.findByEmail(companyInfo.getEmail());
		if(existbyEmail.isPresent()) {
			return new ApiResponseForCreateCompany("Email is already exist!", false);
		}
		
		//GST must be unique.
		Optional<CompanyInfo> existbyGST =  companyRepo.findByGstNumber(companyInfo.getGstNumber());
		if(existbyGST.isPresent()) {
			return new ApiResponseForCreateCompany("Gst Already exist", false);
		}
		companyRepo.save(companyInfo);
		
		
		// JavaSMTP mail
		
		String email= emailService.sendWelcomeEmail(companyInfo.getEmail(),companyInfo.getCompanyName());
	
		return new ApiResponseForCreateCompany("company created successfull",true);
		
		
	}
	
	
	
	
	
}
