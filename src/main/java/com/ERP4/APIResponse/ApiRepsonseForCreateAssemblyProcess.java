package com.ERP4.APIResponse;

public class ApiRepsonseForCreateAssemblyProcess <T> {


		private String massage;
		private boolean success;
		private String errorCode;
		private T data;
		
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
		public String getErrorCode() {
			return errorCode;
		}
		public void setErrorCode(String errorCode) {
			this.errorCode = errorCode;
		}
		public T getData() {
			return data;
		}
		public void setData(T data) {
			this.data = data;
		}
		public ApiRepsonseForCreateAssemblyProcess(String massage, boolean success, String errorCode, T data) {
			super();
			this.massage = massage;
			this.success = success;
			this.errorCode = errorCode;
			this.data = data;
		}
		
		
		
	}


