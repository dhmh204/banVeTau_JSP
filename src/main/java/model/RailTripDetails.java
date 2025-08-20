package model;

public class RailTripDetails {
	private RailTrip railTrip; 
	private RailCar railCar;
	public RailTrip getRailTrip() {
		return railTrip;
	}
	public void setRailTrip(RailTrip railTrip) {
		this.railTrip = railTrip;
	}
	public RailCar getRailCar() {
		return railCar;
	}
	public void setRailCar(RailCar railCar) {
		this.railCar = railCar;
	}
	public RailTripDetails(RailTrip railTrip, RailCar railCar) {
		super();
		this.railTrip = railTrip;
		this.railCar = railCar;
	}
	public RailTripDetails() {
		super();
	}
	public RailTripDetails(RailTrip railTrip) {
		super();
		this.railTrip = railTrip;
	}
	public RailTripDetails(RailCar railCar) {
		super();
		this.railCar = railCar;
	} 
	public String formatDate(String date) {
		String[] arr = date.split("-");
		String year = arr[0];
		String month = arr[1];
		String day = arr[2];
		String newDate = day + "/" + month + "/" + year;
		return newDate; 
	}
	@Override
	public String toString() {
		return "RailTripDetails [railTrip=" + railTrip + ", railCar=" + railCar + "]";
	}
}
