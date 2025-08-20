package model;

public class Employee {
	private String EmpID; 
	private String EmpName; 
	private String CitizenID; 
	private String Position; 
	private String EmpPass; 
	private String EmpAddress; 
	private String TelNo; 
	private String Email;
	public String getEmpID() {
		return EmpID;
	}
	public void setEmpID(String empID) {
		EmpID = empID;
	}
	public String getEmpName() {
		return EmpName;
	}
	public void setEmpName(String empName) {
		EmpName = empName;
	}
	public String getCitizenID() {
		return CitizenID;
	}
	public void setCitizenID(String citizenID) {
		CitizenID = citizenID;
	}
	public String getPosition() {
		return Position;
	}
	public void setPosition(String position) {
		Position = position;
	}
	public String getEmpPass() {
		return EmpPass;
	}
	public void setEmpPass(String empPass) {
		EmpPass = empPass;
	}
	public String getEmpAddress() {
		return EmpAddress;
	}
	public void setEmpAddress(String empAddress) {
		EmpAddress = empAddress;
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
	public Employee(String empID, String empName, String citizenID, String position, String empPass, String empAddress,
			String telNo, String email) {
		super();
		EmpID = empID;
		EmpName = empName;
		CitizenID = citizenID;
		Position = position;
		EmpPass = empPass;
		EmpAddress = empAddress;
		TelNo = telNo;
		Email = email;
	}
	public Employee() {
		super();
	}
	public Employee(String empID) {
		super();
		EmpID = empID;
	} 
	
	
}
