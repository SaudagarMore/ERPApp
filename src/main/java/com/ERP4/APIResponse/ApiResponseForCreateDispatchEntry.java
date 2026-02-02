package com.ERP4.APIResponse;

public class ApiResponseForCreateDispatchEntry <T>{

	public String status;
	public String message;
	private T data;
	private String errorCode;
	
	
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
	public T getData() {
		return data;
	}
	public void setData(T data) {
		this.data = data;
	}
	public String getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	public ApiResponseForCreateDispatchEntry(String status, String message, T data, String errorCode) {
		super();
		this.status = status;
		this.message = message;
		this.data = data;
		this.errorCode = errorCode;
	}
	
	
	
	
	
	
}
