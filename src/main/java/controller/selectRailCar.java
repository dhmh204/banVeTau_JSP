package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import database.CarriageDAO;
import database.ChairDetailsDAO;
import database.RailTripDetailsDAO;
import model.Carriage;
import model.ChairDetails;
import model.RailTripDetails;

/**
 * Servlet implementation class selectTicket
 */
@WebServlet("/do-select-railcar")
public class selectRailCar extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public selectRailCar() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		response.setContentType("text/HTML; charset = UTF-8");
		HttpSession session = request.getSession();
		
		String tripID = request.getParameter("TripID");
		session.setAttribute("tripID", tripID);
		
		
		String RailName = request.getParameter("RailName");
		session.setAttribute("RailName", RailName);
		
		String TimeDepart = request.getParameter("TimeDep");
		session.setAttribute("TimeDepart", TimeDepart);
		
		
		
		String url = "/buyTicket.jsp"; 
		
		RequestDispatcher rd = request.getRequestDispatcher(url); 
		rd.forward(request, response);
	
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
