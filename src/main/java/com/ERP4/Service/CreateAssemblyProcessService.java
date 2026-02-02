package com.ERP4.Service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ERP4.APIResponse.ApiRepsonseForCreateAssemblyProcess;
import com.ERP4.Entity.AssemblyProcess;
import com.ERP4.Entity.ProductionOrder;
import com.ERP4.Repository.AssemblyProcessRepository;
import com.ERP4.Repository.ProductionOrderRepository;

@Service
public class CreateAssemblyProcessService {
 
	@Autowired
	 public AssemblyProcessRepository APRepo;
	 
	@Autowired
	 public ProductionOrderRepository ProOrderrepo;
	
	 
	
	public ApiRepsonseForCreateAssemblyProcess createAssembly(AssemblyProcess ap) {

	    Optional<ProductionOrder> po = ProOrderrepo.findById(ap.getProductionOrderId());

	    if (po.isEmpty()) {
	        return new ApiRepsonseForCreateAssemblyProcess("Production order not found", false, "401", null );
	    }

	    AssemblyProcess apro = new AssemblyProcess();
	    apro.setProductionOrderId(ap.getProductionOrderId());
	    apro.setAssemblyTechnician(ap.getAssemblyTechnician());
	    apro.setAssemblyStartDateTime(ap.getAssemblyStartDateTime());
	    apro.setAssemblyEndDateTime(ap.getAssemblyEndDateTime());
	    apro.setRemarks(ap.getRemarks());

	    ap.getList().forEach(child -> child.setAssemblyProcess(apro));
	    apro.setList(ap.getList());

	    APRepo.save(apro);

	    return new ApiRepsonseForCreateAssemblyProcess("Assembly saved successfully", true, "200", apro);
	}
}
