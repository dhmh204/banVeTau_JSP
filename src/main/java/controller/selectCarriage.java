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
import database.CompartmentDAO;
import model.Carriage;
import model.Compartment;

/**
 * Servlet implementation class selectCarriage
 */
@WebServlet("/do-select-carrige")
public class selectCarriage extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public selectCarriage() {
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

		String carrID = request.getParameter("CarrID");
		session.setAttribute("carrID", carrID);

		String SoToa = request.getParameter("SoToa");
		session.setAttribute("SoToa", SoToa);

		String RailName = (String) session.getAttribute("RailName") + "";
		RailName = (RailName.equals("null")) ? "" : RailName;
		System.out.println("Teen tau la: " + RailName);


		String url = "/buyTicket.jsp";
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

}
