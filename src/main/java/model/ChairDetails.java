package model;

import java.text.DecimalFormat;

public class ChairDetails {
	private Compartment Compartment;
	private Chair Chair;
	private int FloorNum;
	private float Price;
	private RailTrip RailTrip;
	public Compartment getCompartment() {
		return Compartment;
	}
	public void setCompartment(Compartment compartment) {
		Compartment = compartment;
	}
	public Chair getChair() {
		return Chair;
	}
	public void setChair(Chair chair) {
		Chair = chair;
	}
	public int getFloorNum() {
		return FloorNum;
	}
	public void setFloorNum(int floorNum) {
		FloorNum = floorNum;
	}
	public float getPrice() {
		return Price;
	}
	public void setPrice(float price) {
		Price = price;
	}
	public RailTrip getRailTrip() {
		return RailTrip;
	}
	public void setRailTrip(RailTrip railTrip) {
		RailTrip = railTrip;
	}
	public ChairDetails(model.Compartment compartment, model.Chair chair, int floorNum, float price,
			model.RailTrip railTrip) {
		super();
		Compartment = compartment;
		Chair = chair;
		FloorNum = floorNum;
		Price = price;
		RailTrip = railTrip;
	}
	public ChairDetails() {
		super();
	}
	public ChairDetails(model.Compartment compartment, model.Chair chair) {
		super();
		Compartment = compartment;
		Chair = chair;
	}
	
	public String formatMoney() {
		DecimalFormat decimalFormat = new DecimalFormat("#,###VNĐ");
		  String formattedNumber = decimalFormat.format(this.Price);
		  return formattedNumber; 
	}

	

}
