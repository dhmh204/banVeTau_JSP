package model;

public class ArrivalStation {
	private String ArrStationID; 
	private String ArrAddress;
	public String getArrStationID() {
		return ArrStationID;
	}
	public void setArrStationID(String arrStationID) {
		ArrStationID = arrStationID;
	}
	public String getArrAddress() {
		return ArrAddress;
	}
	public void setArrAddress(String arrAddress) {
		ArrAddress = arrAddress;
	}
	public ArrivalStation(String arrStationID, String arrAddress) {
		super();
		ArrStationID = arrStationID;
		ArrAddress = arrAddress;
	}
	public ArrivalStation() {
		super();
	}
	public ArrivalStation(String arrStationID) {
		super();
		ArrStationID = arrStationID;
	}
	@Override
	public String toString() {
		return "ArrivalStation [ArrStationID=" + ArrStationID + ", ArrAddress=" + ArrAddress + "]";
	} 
	
	
	
	
}
