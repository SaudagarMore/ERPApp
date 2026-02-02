package com.ERP4.Contoller;

import com.ERP4.DTO.VendorPOResponseDTO;
import com.ERP4.DTO.vendorPODTO;
import com.ERP4.Service.CreateVendorPOService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/purchaseorder")
public class VendorPOController {

    @Autowired
    private CreateVendorPOService vendorPOService;

    @PostMapping("/createVendorpo")
    public ResponseEntity<?> createVendorPO(@RequestBody vendorPODTO dto) {
        try {
            VendorPOResponseDTO response = vendorPOService.createVendorPO(dto);
            return ResponseEntity.ok()
                    .body(new ApiResponse("success", "Vendor Purchase Order created successfully", response));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiError("failed", e.getMessage(), "INVALID_REFERENCE"));
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(new ApiError("error", "Something went wrong while creating the purchase order", "SERVER_ERROR"));
        }
    }
    
    static class ApiResponse {
        private String status;
        private String message;
        private VendorPOResponseDTO data;

        public ApiResponse(String status, String message, VendorPOResponseDTO data) {
            this.status = status;
            this.message = message;
            this.data = data;
        }

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {
			this.message = message;
		}

		public VendorPOResponseDTO getData() {
			return data;
		}

		public void setData(VendorPOResponseDTO data) {
			this.data = data;
		}
    }

    static class ApiError {
        private String status;
        private String message;
        private String errorCode;

        public ApiError(String status, String message, String errorCode) {
            this.status = status;
            this.message = message;
            this.errorCode = errorCode;
        }

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {
			this.message = message;
		}

		public String getErrorCode() {
			return errorCode;
		}

		public void setErrorCode(String errorCode) {
			this.errorCode = errorCode;
		}
    }
}