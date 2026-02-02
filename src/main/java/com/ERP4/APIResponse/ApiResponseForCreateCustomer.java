package com.ERP4.APIResponse;

public class ApiResponseForCreateCustomer <T>{

	public String status;
	public String message;
	private T data;
	
	public ApiResponseForCreateCustomer(String status, String message, T data) {
		super();
		this.status = status;
		this.message = message;
		this.data = data;
	}
	
	
}
