package com.ERP4.Contoller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ERP4.DTO.GrnResponseDTO;
import com.ERP4.Entity.GRNInfo;
import com.ERP4.Service.CreateGRNInfoService;

@RestController
@RequestMapping("/api/GrnInfo")
public class CreateGrnInfoController {
	
	@Autowired
	private CreateGRNInfoService grnService;
	
	@PostMapping("createGRN")
	public ResponseEntity<?> createGrn(@RequestBody GrnResponseDTO dto){
		
		try {
		GRNInfo save= grnService.createGRN(dto);
			return ResponseEntity.ok().body(Map.of(
					"status", "success",
					"message","GRN created successfully and PO updated succesfully",
					"data", save));
		}
		catch(IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().body(Map.of(
					"status","failed",
					"message", e.getMessage(),
					"data","PO invalid status"));
		}
		catch(Exception e) {
			return ResponseEntity.badRequest().body(Map.of(
					"status","failed",
					"message", "Something went wrong",
					"data","Server error"));
		}
		
	}
	
}
