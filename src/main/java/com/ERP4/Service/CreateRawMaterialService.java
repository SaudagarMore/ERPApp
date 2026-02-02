package com.ERP4.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ERP4.APIResponse.ApiResponseForCreateRawMaterial;
import com.ERP4.Entity.RawMaterial;
import com.ERP4.Repository.RawMaterialRepository;

@Service
public class CreateRawMaterialService  {

	@Autowired
	public RawMaterialRepository rawRepo;
	
	public ApiResponseForCreateRawMaterial createRaw(RawMaterial rw) {
		
		Optional<RawMaterial> existByMaterialName = rawRepo.findBymaterialName(rw.getMaterialName());
		System.out.println("Material name");
		if(existByMaterialName.isPresent()) {
			return new ApiResponseForCreateRawMaterial("Material Name is exist", false);
		}
		
		Optional<RawMaterial> existByMaterialCode = rawRepo.findBymaterialCode(rw.getMaterialCode());
		if(existByMaterialCode.isPresent()) {
			return new ApiResponseForCreateRawMaterial("Material Code is exist", false);
		}
		
		rawRepo.save(rw);
		 return new ApiResponseForCreateRawMaterial("Raw Material created Successfull!!", true);
		 
	}
	
	
}
