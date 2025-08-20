package model;

import java.util.Iterator;

public class BookingDetails {
	private Booking booking; 
	private Chair chair; 
	private Compartment compartment; 
	private Carriage carriage;
	private RailCar railCar;
	public Booking getBooking() {
		return booking;
	}
	public void setBooking(Booking booking) {
		this.booking = booking;
	}
	public Chair getChair() {
		return chair;
	}
	public void setChair(Chair chair) {
		this.chair = chair;
	}
	public Compartment getCompartment() {
		return compartment;
	}
	public void setCompartment(Compartment compartment) {
		this.compartment = compartment;
	}
	public Carriage getCarriage() {
		return carriage;
	}
	public void setCarriage(Carriage carriage) {
		this.carriage = carriage;
	}
	public RailCar getRailCar() {
		return railCar;
	}
	public void setRailCar(RailCar railCar) {
		this.railCar = railCar;
	}
	public BookingDetails(Booking booking, Chair chair, Compartment compartment, Carriage carriage, RailCar railCar) {
		super();
		this.booking = booking;
		this.chair = chair;
		this.compartment = compartment;
		this.carriage = carriage;
		this.railCar = railCar;
	}
	public BookingDetails() {
		super();
	}  
	

	
	
}
