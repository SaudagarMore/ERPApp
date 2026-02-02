package com.ERP4.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ERP4.DTO.GrnResponseDTO;
import com.ERP4.DTO.QCGrnResponseDTO;
import com.ERP4.Entity.GRNInfo;
import com.ERP4.Entity.QCGRNItems;
import com.ERP4.Entity.QCGrn;
import com.ERP4.Entity.VendorPO;
import com.ERP4.Repository.GRNInfoRepository;
import com.ERP4.Repository.QCGRNRepository;

@Service
public class CreateQCGRNService {
 
	@Autowired
	private QCGRNRepository qcRepo;
	
	@Autowired
	private GRNInfoRepository grnRepo;
	
	
	public QCGrn createQCGRN(QCGrnResponseDTO dto) {
		
		//grnId must exist and status must be RECEIVED
		GRNInfo grnid =  grnRepo.findByGrnId(dto.getGrnId());
		if(grnid == null || !"RECEIVED".equalsIgnoreCase(grnid.getGrnStatus())) {
		 	throw new IllegalArgumentException("GRN must be in RECEIVED status for QC");
		}
			
		//QC cannot be repeated for the same GRN
		if(qcRepo.existsByGrnId(dto.getGrnId())) {
			throw new RuntimeException("QC already exists for GRN: " + dto.getGrnId());
		}
		
		//create QC
		QCGrn qc = new QCGrn();
		qc.setGrnId(dto.getGrnId());
		qc.setQcStatus(dto.getQcStatus());
		qc.setCheckedBy(dto.getCheckedBy());
		qc.setQcDate(LocalDate.now());
		qc.setRemarks(dto.getRemarks());
		
		 // Map QC line items
		List<QCGRNItems> items = new ArrayList<>();
		for(QCGRNItems itemDto : dto.getItems()) {
			QCGRNItems item = new QCGRNItems();
			item.setGrnItemId(itemDto.getGrnItemId());
			item.setQcQuantity(itemDto.getQcQuantity());
            item.setQcRemarks(itemDto.getQcRemarks());
            item.setQcgrn(qc);
            items.add(item);
		}
		
		qc.setItems(items);
		
		QCGrn savedQC = qcRepo.save(qc);
		  //  Update GRN status
        if ("APPROVED".equalsIgnoreCase(dto.getQcStatus())) {
        	grnid.setGrnStatus("QC_APPROVED");
            // Optionally trigger inventory stock confirmation
        } else if ("REJECTED".equalsIgnoreCase(dto.getQcStatus())) {
        	grnid.setGrnStatus("QC_REJECTED");
            // Optionally trigger return/rework workflow
        }
        grnRepo.save(grnid);

        return savedQC;
		
	}
}
