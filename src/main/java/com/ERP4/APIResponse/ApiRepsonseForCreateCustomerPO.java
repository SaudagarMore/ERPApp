	package com.ERP4.APIResponse;

public class ApiRepsonseForCreateCustomerPO <T> {
 
	public String massage;
	private String status;
	private T data;
	private String errorCode;
	
	
	
 public ApiRepsonseForCreateCustomerPO(String massage, String status, T data, String errorCode) {
		super();
		this.massage = massage;
		this.status = status;
		this.data = data;
		this.errorCode = errorCode;
	}


 public static <T> ApiRepsonseForCreateCustomerPO <T> success (String message, T data){
	  return new ApiRepsonseForCreateCustomerPO<>("success", message, data, null) ;
 }
 
 public static <T> ApiRepsonseForCreateCustomerPO <T> failure (String message, String errorCode){
	 return new ApiRepsonseForCreateCustomerPO<>("(Failure – 400 Bad Request", message, null,  errorCode ) ;
 }
 
 public static <T> ApiRepsonseForCreateCustomerPO <T> Error (String message, String errorCode){
	 return new ApiRepsonseForCreateCustomerPO<>("Failure – 500 Internal Server Error", message, null,  errorCode ) ;
 }
 
	
}




