package com.ERP4.APIResponse;





public class ApiResponseForCreateRawMaterial {
	private String massage;
	private boolean success;
	
	public String getMassage() {
		return massage;
	}
	public void setMassage(String massage) {
		this.massage = massage;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public ApiResponseForCreateRawMaterial(String massage, boolean success) {
		super();
		this.massage = massage;
		this.success = success;
	}
	
	
	
	
}
