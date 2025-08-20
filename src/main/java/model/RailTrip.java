package model;

import java.sql.Date;
import java.text.SimpleDateFormat;

public class RailTrip {
	private String TripID; 
	private String DeptTime; 
	private Date DeptDate;
	private String ArrTime; 
	private Date ArrDate;
	private RailwayRoute RailwayRoute;
	public String getTripID() {
		return TripID;
	}
	public void setTripID(String tripID) {
		TripID = tripID;
	}
	public String getDeptTime() {
		return DeptTime;
	}
	public void setDeptTime(String deptTime) {
		DeptTime = deptTime;
	}
	public Date getDeptDate() {
		return DeptDate;
	}
	public void setDeptDate(Date deptDate) {
		DeptDate = deptDate;
	}
	public String getArrTime() {
		return ArrTime;
	}
	public void setArrTime(String arrTime) {
		ArrTime = arrTime;
	}
	public Date getArrDate() {
		return ArrDate;
	}
	public void setArrDate(Date arrDate) {
		ArrDate = arrDate;
	}
	public RailwayRoute getRailwayRoute() {
		return RailwayRoute;
	}
	public void setRailwayRoute(RailwayRoute railwayRoute) {
		RailwayRoute = railwayRoute;
	}
	public RailTrip(String tripID, String deptTime, Date deptDate, String arrTime, Date arrDate,
			model.RailwayRoute railwayRoute) {
		super();
		TripID = tripID;
		DeptTime = deptTime;
		DeptDate = deptDate;
		ArrTime = arrTime;
		ArrDate = arrDate;
		RailwayRoute = railwayRoute;
	}
	public RailTrip() {
		super();
	}
	public RailTrip(String tripID) {
		super();
		TripID = tripID;
	}

	public String formatDeptDate() {
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
	    String formattedDate = dateFormat.format(this.DeptDate);
	    return formattedDate; 
	}
	
	
	

}
