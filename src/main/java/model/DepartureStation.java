package model;

public class DepartureStation {
	private String DeptStationID; 
	private String DeptAddress;
	public String getDeptStationID() {
		return DeptStationID;
	}
	public void setDeptStationID(String deptStationID) {
		DeptStationID = deptStationID;
	}
	public String getDeptAddress() {
		return DeptAddress;
	}
	public void setDeptAddress(String deptAddress) {
		DeptAddress = deptAddress;
	}
	public DepartureStation(String deptStationID, String deptAddress) {
		super();
		DeptStationID = deptStationID;
		DeptAddress = deptAddress;
	}
	public DepartureStation() {
		super();
	}
	public DepartureStation(String deptStationID) {
		super();
		DeptStationID = deptStationID;
	}
	@Override
	public String toString() {
		return "DepartureStation [DeptStationID=" + DeptStationID + ", DeptAddress=" + DeptAddress + "]";
	}
	
	
	
}
