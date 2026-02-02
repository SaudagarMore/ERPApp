package com.ERP4.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.ERP4.APIResponse.*;
import com.ERP4.Entity.VendorInfo;
import com.ERP4.Repository.VendorInfoRepository;

@Service
public class CreateVendorService {
	
	@Autowired
	private VendorInfoRepository vendorInfoRepo;

	    public  ApiResponseForCreateVendor createVendor(VendorInfo vendorinfo) {
		
		Optional<VendorInfo> existByEmail = vendorInfoRepo.findByEmail(vendorinfo.getEmail());
		if(existByEmail.isPresent()) {
			return new ApiResponseForCreateVendor("Email already exist!! ", "false" , null );
		}
		Optional<VendorInfo> existbyGST =  vendorInfoRepo.findByGstNumber(vendorinfo.getGstNumber());
		if(existbyGST.isPresent()) {
			return new ApiResponseForCreateVendor("Gst Already exist", "false", null);
		}
		vendorInfoRepo.save(vendorinfo);
		
		return new ApiResponseForCreateVendor("Vendor created succesfully","Success", vendorinfo);
	}


}

	
