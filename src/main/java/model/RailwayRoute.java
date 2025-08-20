package model;

public class RailwayRoute {
	private String RouteID; 
	private DepartureStation DepartureStation; 
	private ArrivalStation ArrivalStation;
	public String getRouteID() {
		return RouteID;
	}
	public void setRouteID(String routeID) {
		RouteID = routeID;
	}

	public DepartureStation getDepartureStation() {
		return DepartureStation;
	}
	public void setDepartureStation(DepartureStation departureStation) {
		DepartureStation = departureStation;
	}
	public ArrivalStation getArrivalStation() {
		return ArrivalStation;
	}
	public void setArrivalStation(ArrivalStation arrivalStation) {
		ArrivalStation = arrivalStation;
	}
	public RailwayRoute(String routeID,  model.DepartureStation departureStation,
			model.ArrivalStation arrivalStation) {
		super();
		RouteID = routeID;

		DepartureStation = departureStation;
		ArrivalStation = arrivalStation;
	}
	public RailwayRoute() {
		super();
	}
	public RailwayRoute(String routeID) {
		super();
		RouteID = routeID;
	}
	public RailwayRoute(model.DepartureStation departureStation, model.ArrivalStation arrivalStation) {
		super();
		DepartureStation = departureStation;
		ArrivalStation = arrivalStation;
	} 
	
	
	

}
