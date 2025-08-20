package controller;

import java.io.IOException;
import java.lang.reflect.Array;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import database.ArrivalStationDAO;
import database.DepartureStationDAO;
import database.RailTripDetailsDAO;
import database.RailwayRouteDAO;
import model.ArrivalStation;
import model.DepartureStation;
import model.RailTripDetails;
import model.RailwayRoute;

/**
 * Servlet implementation class buyTicketController
 */
@WebServlet("/do-buy-ticket")
public class trainSearch extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public trainSearch() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		response.setContentType("text/HTML; charset = UTF-8");
		HttpSession session = request.getSession();
		
		String departureStation = request.getParameter("departure-station");
		String destinationStation = request.getParameter("destination-station");
		String startDate = request.getParameter("start-date");
		session.setAttribute("startDate", startDate);

		session.setAttribute("startDateFormat", formatDate(startDate));
	

		
		int check = 0;
		String url =""; 
		String page = request.getParameter("page"); 
		if(page.equals("index")) {
			url = "/index.jsp"; 
		} else if(page.equals("buyticket")) {
			url = "/buyTicket.jsp"; 
		}

		DepartureStationDAO dsDAO = new DepartureStationDAO();
		ArrivalStationDAO asDAO = new ArrivalStationDAO();

		DepartureStation ds = dsDAO.checkExist(departureStation);
		ArrivalStation as = asDAO.checkExist(destinationStation);

		if (ds == null || as == null) {
			if (ds == null) {
				request.setAttribute("error_DepartureStation", "Ga đi không tồn tại");
			}
			if (as == null) {
				request.setAttribute("error_DestinationStation", "Ga đến không tồn tại");
			}
			check += 1;
		} else {
			RailwayRouteDAO rrDAO = new RailwayRouteDAO();
			RailwayRoute rr = rrDAO.checkRailwayRoute(new RailwayRoute(ds, as));
			if (rr == null) {
				request.setAttribute("error_RailwayRoute", "Không tìm thấy tàu đi cho tuyến của bạn!");
				check++;
			}

		}

		if (check == 0) {
			url = "/buyTicket.jsp";
			session.setAttribute("departureStation", ds.getDeptAddress());
			session.setAttribute("destinationStation", as.getArrAddress());
			

			RailTripDetailsDAO rtdDAO = new  RailTripDetailsDAO();
			ArrayList<RailTripDetails> arrTrip = new ArrayList<RailTripDetails>();
			arrTrip = rtdDAO.selectAllRailTrip(ds.getDeptAddress(), as.getArrAddress(), startDate); 
			session.setAttribute("arrTrip", arrTrip);
		}

		RequestDispatcher rd = request.getRequestDispatcher(url);
		rd.forward(request, response);

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}
	
	public String formatDate(String date) {
		String[] arr = date.split("-");
		String year = arr[0];
		String month = arr[1];
		String day = arr[2];
		String newDate = day + "/" + month + "/" + year;
		return newDate; 
	}
	
	
}
