package com.parking.parkingapi.dto;

public class BookingRequest {
    
	
	private Long parkingSpaceId;
    private String fromTime;
    private String toTime;
	public Long getParkingSpaceId() {
		return parkingSpaceId;
	}
	public void setParkingSpaceId(Long parkingSpaceId) {
		this.parkingSpaceId = parkingSpaceId;
	}
	public String getFromTime() {
		return fromTime;
	}
	public void setFromTime(String fromTime) {
		this.fromTime = fromTime;
	}
	public String getToTime() {
		return toTime;
	}
	public void setToTime(String toTime) {
		this.toTime = toTime;
	}
    
    
}
