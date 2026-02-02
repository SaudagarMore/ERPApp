package com.ERP4.Contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ERP4.APIResponse.ApiResponseForCreateInventoryMaterial;
import com.ERP4.APIResponse.ApiResponseForCreateRawMaterial;
import com.ERP4.Entity.InventoryItems;
import com.ERP4.Entity.InventoryMaterials;
import com.ERP4.Entity.RawMaterial;
import com.ERP4.Service.CreateInventoryService;

@RestController
@RequestMapping("api/InventoryMaterial")
public class CreateInventoryController {

    @Autowired
    private CreateInventoryService inventoryservice;

    @PostMapping("/addInventoryMaterial")
    public ApiResponseForCreateInventoryMaterial create(@RequestBody InventoryMaterials materials) {
        return inventoryservice.saveInventoryMaterial(materials);
    }

}

