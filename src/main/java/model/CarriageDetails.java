package model;

public class CarriageDetails {
	private Compartment Compartment;
	private Carriage Carriage;
	private int QtySold; 
	public Compartment getCompartment() {
		return Compartment;
	}
	public void setCompartment(Compartment compartment) {
		Compartment = compartment;
	}
	public Carriage getCarriage() {
		return Carriage;
	}
	public void setCarriage(Carriage carriage) {
		Carriage = carriage;
	}
	public int getQtySold() {
		return QtySold;
	}
	public void setQtySold(int qtySold) {
		QtySold = qtySold;
	}
	public CarriageDetails(model.Compartment compartment, model.Carriage carriage, int qtySold) {
		super();
		Compartment = compartment;
		Carriage = carriage;
		QtySold = qtySold;
	}
	public CarriageDetails() {
		super();
	}
	public CarriageDetails(model.Compartment compartment, model.Carriage carriage) {
		super();
		Compartment = compartment;
		Carriage = carriage;
	}
	public CarriageDetails(model.Compartment compartment) {
		super();
		Compartment = compartment;
	} 

	
	
}
