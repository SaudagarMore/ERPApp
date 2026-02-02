package com.ERP4.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ERP4.APIResponse.ApiResponseForCreateVendor;
import com.ERP4.Entity.VendorInfo;
import com.ERP4.Service.CreateVendorService;

@RestController
@RequestMapping("/api/vendor")
public class CreateVendorController {

	@Autowired
	public CreateVendorService vendorService;
	
	@PostMapping("/registervendor")
	public ApiResponseForCreateVendor createVendor(@RequestBody VendorInfo vi) {
//		vendorService.createVendor(vi);
//		return new ApiResponseForCreateVendor("Vendor created successfull!!", "Success", vi);
        return (vendorService.createVendor(vi));
	}
}