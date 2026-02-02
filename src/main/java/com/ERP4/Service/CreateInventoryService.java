package com.ERP4.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ERP4.APIResponse.ApiResponseForCreateInventoryMaterial;
import com.ERP4.APIResponse.ApiResponseForCreateRawMaterial;
import com.ERP4.DTO.InventoryDTO;
import com.ERP4.Entity.GRNInfo;
import com.ERP4.Entity.GRNItems;
import com.ERP4.Entity.InventoryItems;
import com.ERP4.Entity.InventoryMaterials;
import com.ERP4.Entity.RawMaterial;
import com.ERP4.Repository.GRNInfoRepository;
import com.ERP4.Repository.InventoryItemsRepository;
import com.ERP4.Repository.InventoryRepository;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;

@Service
public class CreateInventoryService {

    @Autowired
    private InventoryRepository inventoryRepo;

    @Autowired
    private InventoryItemsRepository iRepo;

    public ApiResponseForCreateInventoryMaterial saveInventoryMaterial(InventoryMaterials materials) {

        if(materials.getItems() != null) {
            for (InventoryItems item : materials.getItems()) {
                item.setSaveInveMaterial(materials);  // IMPORTANT
            }
        }

        inventoryRepo.save(materials);  // cascade = ALL will save children

        return new ApiResponseForCreateInventoryMaterial("Inventory Created", true);
    }

}
