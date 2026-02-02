package com.ERP4.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ERP4.APIResponse.ApiRepsonseForCreateAssemblyProcess;
import com.ERP4.Entity.AssemblyProcess;

import com.ERP4.Service.CreateAssemblyProcessService;

@RestController
@RequestMapping("api/production/assembly")
public class CreateAssemblyProcessController {
  
	@Autowired
	private CreateAssemblyProcessService  assemblyService;
	
	@PostMapping("/createAssembly")
	public ApiRepsonseForCreateAssemblyProcess  createAssembly(@RequestBody AssemblyProcess ap) {
		
	
		return assemblyService.createAssembly(ap);
		
	}
	
	
}
