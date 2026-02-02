package com.ERP4.APIResponse;

public class ApiResponseForCreateProductionOrder {

	  private String status;
	    private String message;
	    private Object data;

	    public ApiResponseForCreateProductionOrder(String status, String message, Object data) {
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

		public Object getData() {
			return data;
		}

		public void setData(Object data) {
			this.data = data;
		}

	

		public ApiResponseForCreateProductionOrder() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
		
}
