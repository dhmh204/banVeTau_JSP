package controller;

import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import database.BookingDAO;
import database.BookingDetailsDAO;
import model.Booking;
import model.BookingDetails;
import model.Customer;

/**
 * Servlet implementation class canceled
 */
@WebServlet("/canceled")
public class canceled extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public canceled() {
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

		String BookingID = request.getParameter("id-booking");
		request.setAttribute("BookingID", BookingID);

		String Email = request.getParameter("Email");
		request.setAttribute("Email", Email);

		String phone = request.getParameter("phone");
		request.setAttribute("phone", phone);

		BookingDAO bDAO = new BookingDAO();
		Booking booking = bDAO.selectById(new Booking(BookingID));
		int check = 0;
		String error= ""; 
		if (booking == null) {
			error+="Mã đặt chỗ không đúng, vui lòng kiểm tra lại!";
			check++;
		} else {
			System.out.println(booking);
			Customer cus = booking.getCust();
			System.out.println(cus);
			if (!cus.getEmail().equals(Email) && !cus.getTelNo().equals(phone)) {
				if (!cus.getEmail().equals(Email)) {
					error+="Không đúng email, vui lòng kiểm tra lại!\n";
					
				}
				if (!cus.getTelNo().equals(phone)) {
					error+="Không đúng sdt, vui lòng kiểm tra lại!\n";
					
				}
				check++;
			} else {
				//Kiểm tra xem thanh toán bằng gì? 
				if(booking.getPayMethod().equals("Thanh toán bằng tiền mặt")) {
					error+="Đơn này được thanh toán bằng tiền mặt. \nVui lòng đến tại ga để tiến hành hủy vé!!\n";
					check++; 
				}
				// Kiểm tra xem ngày đi có <= ngày hiện tại không
				java.util.Date S_BookingDate = booking.getRailTrip().getDeptDate();
				System.out.println("Ngày đặt: " + S_BookingDate);

				// Chuyển thành dạng date
				SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

				java.util.Date currentDate = new java.util.Date();
				System.out.println("Ngày htai: " + currentDate);

				System.out.println("Ngày đặt: " + S_BookingDate);
				LocalDate ldBooking = LocalDate.of(S_BookingDate.getYear(), S_BookingDate.getMonth(),
						S_BookingDate.getDate());
				LocalDate ldCurrent = LocalDate.of(currentDate.getYear(), currentDate.getMonth(),
						currentDate.getDate());
				long daysDiff = ldCurrent.until(ldBooking, ChronoUnit.DAYS);
				if (daysDiff < 1) {
					error+="Vé chỉ được hủy ít nhất trước 1 ngày xuát phát\n";
					check++;
				}
			}
		}
		request.setAttribute("error", error);
		String url = "Canceled.jsp";
		if(check==0) {
			BookingDetailsDAO bkDAO = new BookingDetailsDAO(); 
			ArrayList<BookingDetails> arr = bkDAO.selectAllByBookingID(booking.getBookingID()); 
			bkDAO.deleteAll(arr);
			bDAO.delete(booking); 
			url = "successCanceled.jsp"; 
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

}
