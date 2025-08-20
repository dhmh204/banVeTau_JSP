package model;

public class Customer {
	private String CustID;
	private String CustName; 
	private String CitizenID; 
	private String CustAddress; 
	private String TelNo; 
	private String Email;
	public String getCustID() {
		return CustID;
	}
	public void setCustID(String custID) {
		this.CustID = custID;
	}
	public String getCustName() {
		return CustName;
	}
	public void setCustName(String custName) {
		CustName = custName;
	}
	public String getCitizenID() {
		return CitizenID;
	}
	public void setCitizenID(String citizenID) {
		CitizenID = citizenID;
	}
	public String getCustAddress() {
		return CustAddress;
	}
	public void setCustAddress(String custAddress) {
		CustAddress = custAddress;
	}
	public String getTelNo() {
		return TelNo;
	}
	public void setTelNo(String telNo) {
		TelNo = telNo;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public Customer(String custID, String custName, String citizenID, String custAddress, String telNo, String email) {
		super();
		this.CustID = custID;
		CustName = custName;
		CitizenID = citizenID;
		CustAddress = custAddress;
		TelNo = telNo;
		Email = email;
	}
	public Customer() {
		
	}
	
	public Customer(String custID) {
		super();
		CustID = custID;
	}
	@Override
	public String toString() {
		return "Customer [CustID=" + CustID + ", CustName=" + CustName + ", CitizenID=" + CitizenID + ", CustAddress="
				+ CustAddress + ", TelNo=" + TelNo + ", Email=" + Email + "]";
	}
	
	
	

}
