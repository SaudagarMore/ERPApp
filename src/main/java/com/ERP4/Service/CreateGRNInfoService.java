package com.ERP4.Service;

import java.sql.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ERP4.Contoller.CreateCompanyContoller;
import com.ERP4.DTO.GrnResponseDTO;
import com.ERP4.DTO.GrnResponseDTO.ItemDTO;
import com.ERP4.Entity.GRNInfo;
import com.ERP4.Entity.GRNItems;
import com.ERP4.Entity.VendorPO;
import com.ERP4.Repository.GRNInfoRepository;
import com.ERP4.Repository.GRNItemsRepository;
import com.ERP4.Repository.VendorPORepository;

@Service
public class CreateGRNInfoService {

	
    @Autowired
    private GRNInfoRepository  grnrepo;
    
    @Autowired
    private VendorPORepository vendorPORepo;

   
    public GRNInfo createGRN(GrnResponseDTO grnResponse) {
    	//poId must exist in vendor_purchase_order and have status PENDING.
    VendorPO vp= vendorPORepo.findByvendorPOId(grnResponse.getVendorpoId());
    if(vp == null || !"PENDING".equalsIgnoreCase(vp.getStatus())) {
    	throw new IllegalArgumentException("Purchase order not found, not in pending status");
    }
    
    GRNInfo grn = new GRNInfo();
    grn.setGrnId("1");
    grn.setPoId(grnResponse.getVendorpoId());
    grn.setVendorId(grnResponse.getVendorId());
    grn.setReceivedDate(grnResponse.getReceivedDate());
    grn.setGrnStatus("Received");
    grn.setReceivedBy(grnResponse.getReceivedBy());
    grn.setRemarks(grnResponse.getRemarks());
    
    List<GRNItems> list = grnResponse.getItems().stream().map(itemDTO ->{
    	
    	GRNItems items = new GRNItems();
    	items.setMaterialId(itemDTO.getMaterialId());
    	items.setReceivedQuantity(itemDTO.getReceivedQuantity());
    	items.setAcceptedQuantity(itemDTO.getAcceptedQuantity());
    	items.setRejectedQuantity(itemDTO.getRejectedQuantity());
    	items.setBatchNo(itemDTO.getBatchNo());
    	items.setExpiryDate(itemDTO.getExpiryDate());
//    	items.setGrnInfo(itemDTO.get) ;
    	return items;
    }).collect(Collectors.toList());
    
    grn.setItems(list);
    
    GRNInfo saveGrn = grnrepo.save(grn);
   
    vp.setStatus("GRN Approved!");
    vendorPORepo.save(vp);
    
    	return saveGrn;
    	
    }
	
}
