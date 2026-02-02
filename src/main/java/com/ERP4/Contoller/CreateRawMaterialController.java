package com.ERP4.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ERP4.APIResponse.ApiResponseForCreateRawMaterial;
import com.ERP4.Entity.RawMaterial;
import com.ERP4.Service.CreateRawMaterialService;

@RestController
@RequestMapping("api/RawMaterial")
public class CreateRawMaterialController {

	@Autowired
	public CreateRawMaterialService rawService;
	
	@PostMapping("/addRawMaterial")
	public ApiResponseForCreateRawMaterial createRawMaterial(@RequestBody RawMaterial rm) {
		return rawService.createRaw(rm);
	}
	
	
}
