package com.ERP4.APIResponse;

public class ApiResponseForCreateQualityDetails {

		private String Status;
		private String message;
		
		//getters and setter
		
		
		public String getStatus() {
			return Status;
		}
		public void setStatus(String status) {
			Status = status;
		}
		public String getMessage() {
			return message;
		}
		public void setMessage(String message) {
			this.message = message;
		}
		public ApiResponseForCreateQualityDetails(String status, String message) {
			super();
			Status = status;
			this.message = message;
		}
		public ApiResponseForCreateQualityDetails() {
			super();
			// TODO Auto-generated constructor stub
		}
		
		
		
	}

