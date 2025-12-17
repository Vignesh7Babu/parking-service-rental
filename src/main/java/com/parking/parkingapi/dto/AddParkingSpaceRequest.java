package com.parking.parkingapi.dto;

import java.time.LocalTime;

public class AddParkingSpaceRequest {
	
	 	private String areaName;
	    private String pincode;

	    private LocalTime availableFrom;
	    private LocalTime availableTo;

	    private double pricePerHour;

	    private Long hostId;

		public String getAreaName() {
			return areaName;
		}

		public void setAreaName(String areaName) {
			this.areaName = areaName;
		}

		public String getPincode() {
			return pincode;
		}

		public void setPincode(String pincode) {
			this.pincode = pincode;
		}

		public LocalTime getAvailableFrom() {
			return availableFrom;
		}

		public void setAvailableFrom(LocalTime availableFrom) {
			this.availableFrom = availableFrom;
		}

		public LocalTime getAvailableTo() {
			return availableTo;
		}

		public void setAvailableTo(LocalTime availableTo) {
			this.availableTo = availableTo;
		}

		public double getPricePerHour() {
			return pricePerHour;
		}

		public void setPricePerHour(double pricePerHour) {
			this.pricePerHour = pricePerHour;
		}

		public Long getHostId() {
			return hostId;
		}

		public void setHostId(Long hostId) {
			this.hostId = hostId;
		}
	    
	    

}
