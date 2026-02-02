package com.ERP4.APIResponse;

import javax.xml.crypto.Data;

public class ApiResponseForCreateFinishedGoods <T>{

		public String status;
		public String message;
		private String errorCode;
		private T data;
		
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
		public ApiResponseForCreateFinishedGoods(String status, String message, String errorCode, T data) {
			super();
			this.status = status;
			this.message = message;
			this.errorCode = errorCode;
			this.data = data;
		}
		
		
		
		
		
		
		
		
		
		
		
		
	

}
