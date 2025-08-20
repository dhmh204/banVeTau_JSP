package model;

import java.sql.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Booking {
	private String BookingID; 
	private Customer Cust; 
	private Employee Emp; 
	private String BookingDate; 
	private String PayMethod; 
	private String PayDate; 
	private String Note; 
	private String StatusBKD;
	private RailTrip RailTrip;
	public Booking(String bookingID, Customer cust, Employee emp, String bookingDate, String payMethod, String payDate,
			String note, String statusBKD, model.RailTrip railTrip) {
		super();
		BookingID = bookingID;
		Cust = cust;
		Emp = emp;
		BookingDate = bookingDate;
		PayMethod = payMethod;
		PayDate = payDate;
		Note = note;
		StatusBKD = statusBKD;
		RailTrip = railTrip;
	}
	public String getBookingID() {
		return BookingID;
	}
	public void setBookingID(String bookingID) {
		BookingID = bookingID;
	}
	public Customer getCust() {
		return Cust;
	}
	public void setCust(Customer cust) {
		Cust = cust;
	}
	public Employee getEmp() {
		return Emp;
	}
	public void setEmp(Employee emp) {
		Emp = emp;
	}
	public String getBookingDate() {
		return BookingDate;
	}
	public void setBookingDate(String bookingDate) {
		BookingDate = bookingDate;
	}
	public String getPayMethod() {
		return PayMethod;
	}
	public void setPayMethod(String payMethod) {
		PayMethod = payMethod;
	}
	public String getPayDate() {
		return PayDate;
	}
	public void setPayDate(String payDate) {
		PayDate = payDate;
	}
	public String getNote() {
		return Note;
	}
	public void setNote(String note) {
		Note = note;
	}
	public String getStatusBKD() {
		return StatusBKD;
	}
	public void setStatusBKD(String statusBKD) {
		StatusBKD = statusBKD;
	}
	public RailTrip getRailTrip() {
		return RailTrip;
	}
	public void setRailTrip(RailTrip railTrip) {
		RailTrip = railTrip;
	}
	public Booking() {
		super();
	}
	public Booking(String bookingID) {
		super();
		BookingID = bookingID;
	}
	@Override
	public String toString() {
		return "Booking [BookingID=" + BookingID + ", Cust=" + Cust + ", Emp=" + Emp + ", BookingDate=" + BookingDate
				+ ", PayMethod=" + PayMethod + ", PayDate=" + PayDate + ", Note=" + Note + ", StatusBKD=" + StatusBKD
				+ ", RailTrip=" + RailTrip + "]";
	} 
	
	

	
}
