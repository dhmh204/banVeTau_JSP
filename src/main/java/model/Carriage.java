package model;

public class Carriage {
	private String CarrID; 
	private RailCar RailCar; 
	private String ServiceType;
	public String getCarrID() {
		return CarrID;
	}
	public void setCarrID(String carrID) {
		CarrID = carrID;
	}
	public RailCar getRailCar() {
		return RailCar;
	}
	public void setRailCar(RailCar railCar) {
		RailCar = railCar;
	}

	
	public String getServiceType() {
		return ServiceType;
	}
	public void setServiceType(String serviceType) {
		ServiceType = serviceType;
	}
	public Carriage(String carrID, RailCar railCar,  String serviceType) {
		super();
		CarrID = carrID;
		RailCar = railCar;
		ServiceType = serviceType;
	}
	public Carriage() {
		super();
	}
	public Carriage(String carrID) {
		super();
		CarrID = carrID;
	}

	
	
}
