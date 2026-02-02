package com.ERP4.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class DispatchEntry {

			@Id
			@GeneratedValue(strategy = GenerationType.AUTO)
			private Integer id;
			private String packagingId;
			private LocalDate dispatchDate;
			private String vehicleNumber;
			private String driverName;
			private Integer dispatchedQuantity;
			private String destination;
			private String remarks;
			public String getPackagingId() {
				return packagingId;
			}
			public void setPackagingId(String packagingId) {
				this.packagingId = packagingId;
			}
			public LocalDate getDispatchDate() {
				return dispatchDate;
			}
			public void setDispatchDate(LocalDate dispatchDate) {
				this.dispatchDate = dispatchDate;
			}
			public String getVehicleNumber() {
				return vehicleNumber;
			}
			public void setVehicleNumber(String vehicleNumber) {
				this.vehicleNumber = vehicleNumber;
			}
			public String getDriverName() {
				return driverName;
			}
			public void setDriverName(String driverName) {
				this.driverName = driverName;
			}
			public Integer getDispatchedQuantity() {
				return dispatchedQuantity;
			}
			public void setDispatchedQuantity(Integer dispatchedQuantity) {
				this.dispatchedQuantity = dispatchedQuantity;
			}
			public String getDestination() {
				return destination;
			}
			public void setDestination(String destination) {
				this.destination = destination;
			}
			public String getRemarks() {
				return remarks;
			}
			public void setRemarks(String remarks) {
				this.remarks = remarks;
			}
			public DispatchEntry(String packagingId, LocalDate dispatchDate, String vehicleNumber, String driverName,
					Integer dispatchedQuantity, String destination, String remarks) {
				super();
				this.packagingId = packagingId;
				this.dispatchDate = dispatchDate;
				this.vehicleNumber = vehicleNumber;
				this.driverName = driverName;
				this.dispatchedQuantity = dispatchedQuantity;
				this.destination = destination;
				this.remarks = remarks;
			}

			
			

}
