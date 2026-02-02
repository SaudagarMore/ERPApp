package com.ERP4.Service;

//import com.ERP4.DTO.VendorPODTO;
import com.ERP4.DTO.VendorPOItemDTO;
import com.ERP4.DTO.VendorPOResponseDTO;
import com.ERP4.DTO.vendorPODTO;
import com.ERP4.Entity.VendorPO;
import com.ERP4.Entity.vendorPOItems;
//import com.ERP4.Entity.VendorPOItem;
import com.ERP4.Repository.VendorPORepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CreateVendorPOService {

    @Autowired
    private VendorPORepository vendorPORepo;

    
    //It takes a vendorPODTO (Data Transfer Object) — usually received from an API request — 
    //and returns a VendorPOResponseDTO that’s sent back to the client
    public VendorPOResponseDTO createVendorPO(vendorPODTO dto) {
//    Validation:vendorId must exist in vendors table.
//    materialId must exist in raw_materials table.
//    status must be one of (PENDING, APPROVED, DISPATCHED, RECEIVED).    
    	
    	
    		//Create a new Purchase Order (PO) Entity
    		VendorPO po = new VendorPO();
        po.setVendorId(dto.getVendorId());
        po.setOrderDate(dto.getOrderDate());
        po.setExpectedDelivery(dto.getExpectedDelivery());
        po.setStatus(dto.getStatus());
        po.setTotalAmount(dto.getTotalAmount());
        po.setRemarks(dto.getRemarks());

        //Convert Item DTOs → Entity Objects
        List<vendorPOItems> items = new ArrayList<>();
        
        
        for (VendorPOItemDTO itemDTO : dto.getItems()) //The DTO likely contains a list of purchase order items (dto.getItems()).
        {
            vendorPOItems item = new vendorPOItems();
            item.setMaterialId(itemDTO.getMaterialId());
            item.setQuantity(itemDTO.getQuantity());
            item.setUnitPrice(itemDTO.getUnitPrice());
            
            item.setVendorPO(po);// establishes relationship (foreign key)
            items.add(item);
        }
        
        //Attach Items to the Parent PO(Assigns the list of vendorPOItems to the main VendorPO entity.
        //Now, the VendorPO has a full list of child items — ready to be saved.)
        po.setItems(items);

        VendorPO savedPO = vendorPORepo.save(po);//Save to Database

        // Prepare the Response DTO
        VendorPOResponseDTO response = new VendorPOResponseDTO();
        
        response.setPoId("PO-" + dto.getOrderDate().toString().replace("-", "") + "-" + String.format("%04d", savedPO.getVendorPOId()));
        response.setVendorId(savedPO.getVendorId());
        response.setOrderDate(savedPO.getOrderDate());
        response.setExpectedDelivery(savedPO.getExpectedDelivery());
        response.setStatus(savedPO.getStatus());
        response.setTotalAmount(savedPO.getTotalAmount());
        response.setRemarks(savedPO.getRemarks());
        response.setCreatedAt(savedPO.getCreatedAt());
        response.setUpdatedAt(savedPO.getUpdatedAt());
        
        //Build List of Item DTOs for the Response
        List<VendorPOResponseDTO.ItemDTO> itemList = new ArrayList<>();
        long counter = 1;
        for (vendorPOItems item : savedPO.getItems()) {
            VendorPOResponseDTO.ItemDTO itemDTO = new VendorPOResponseDTO.ItemDTO();
            itemDTO.setItemId("POI-" + String.format("%05d", counter++));
            itemDTO.setMaterialId(item.getMaterialId());
            itemDTO.setQuantity(item.getQuantity());
            itemDTO.setUnitPrice(item.getUnitPrice());
            itemDTO.setTotalPrice(item.getQuantity() * item.getUnitPrice());
            itemList.add(itemDTO);
        }

        //Attach Items and Return Response
        response.setItems(itemList);
        return response;
    }
}