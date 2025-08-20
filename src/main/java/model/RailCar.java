package model;

public class RailCar {
	private String RailID; 
	private String RailName;
	public String getRailID() {
		return RailID;
	}
	public void setRailID(String railID) {
		RailID = railID;
	}
	public String getRailName() {
		return RailName;
	}
	public void setRailName(String railName) {
		RailName = railName;
	}
	public RailCar(String railID, String railName) {
		super();
		RailID = railID;
		RailName = railName;
	}
	public RailCar() {
		super();
	}
	public RailCar(String railID) {
		super();
		RailID = railID;
	}
	
	
	
	
	
}
