package controller;

import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.security.auth.message.callback.PrivateKeyCallback.Request;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import database.BookingDAO;
import database.BookingDetailsDAO;
import database.CarriageDAO;
import database.ChairDAO;
import database.CompartmentDAO;
import database.CustomerDAO;
import database.EmployeeDAO;
import database.RailCarDAO;
import database.RailTripDAO;
import model.Booking;
import model.BookingDetails;
import model.Carriage;
import model.Chair;
import model.Compartment;
import model.Customer;
import model.Employee;
import model.RailCar;
import model.RailTrip;



/**
 * Servlet implementation class confirmBooking
 */
@WebServlet("/do-confirm")
public class confirmBooking extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public confirmBooking() {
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
		
		String Name = request.getParameter("Name");
		session.setAttribute("Name", Name);
		
		String CitizenID = request.getParameter("CitizenID");
		session.setAttribute("CitizenID", CitizenID);
		
		String PhoneNumber = request.getParameter("PhoneNumber");
		session.setAttribute("PhoneNumber", PhoneNumber);
		
		String Address = request.getParameter("Address");
		session.setAttribute("Address", Address);
		
		String Email = request.getParameter("Email");
		session.setAttribute("Email", Email);
		
		String retypeEmail = request.getParameter("retypeEmail");
		session.setAttribute("retypeEmail", retypeEmail);
		
		String Payment = request.getParameter("Payment");
		session.setAttribute("Payment", Payment);
		
		System.out.println("formattedDate");
		
		int check=0; 
		if(!Email.equals(retypeEmail)) {
			check+=1; 
			request.setAttribute("e_Email", "Email không khớp");
		}
		
		
		Pattern phoneNumberPattern = Pattern.compile("0\\d{9}");
		Matcher matcherPhone = phoneNumberPattern.matcher(PhoneNumber); 
		if(!matcherPhone.matches()) {
			check +=1;
			request.setAttribute("e_PhoneNumber", "Định dạng số điện thoại chưa đúng");
		}
		
		Pattern CitizenIDPattern = Pattern.compile("\\d{12}");
		Matcher matcherCitizenID = CitizenIDPattern.matcher(CitizenID);
		if(!matcherCitizenID.matches()) {
			check +=1;
			request.setAttribute("e_CitizenID", "Định dạng số giấy tờ chưa đúng (12 số)");
		}
		
		String url = "successBooking.jsp";
		if(check !=0) {
			url = "Payment.jsp";
		}else {
			CustomerDAO csDAO = new CustomerDAO(); 
			Customer customer; 
			System.out.println("sdt: " + PhoneNumber);
			Customer checkCitizenID = csDAO.checkExistCitizenID(CitizenID); 
			Customer checkEmail =csDAO.checkExistEmail(Email); 
			Customer checkTelNo =csDAO.checkExistTelNo(PhoneNumber); 
			String CustID = randomID();
			//chưa từng đặt hàng
			if( checkCitizenID == null &&  checkEmail ==null && checkTelNo==null ) {
				
				System.out.println("CustID" + CustID);
				//insert 1 khách hàng mới 
				customer = new Customer(CustID, Name, CitizenID, Address, PhoneNumber, Email);
				csDAO.insert(customer);
			}
			else {
				String custID ="";
				if(checkCitizenID!=null) {
					custID = checkCitizenID.getCustID(); 
				}else if(checkEmail!=null) {
					custID = checkEmail.getCustID(); 
				}else if(checkTelNo!=null) {
					custID = checkTelNo.getCustID(); 
				}
				customer = new Customer(custID, Name, CitizenID, Address, PhoneNumber, Email); 
				csDAO.update(customer); 
			}
				//mặc định nhân viên là NV00001
				EmployeeDAO empDAO = new EmployeeDAO(); 
				Employee emp = empDAO.selectById(new Employee("NV00001")); 
				
				//insert vô booking
				//Lấy ngày đặt 
				java.util.Date currentDate = new java.util.Date();
				SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
				String formattedDate = dateFormat.format(currentDate);
				System.out.println(formattedDate);
				
				//Lấy hình thức thanh toán
				String valuePayment = ""; 
				if(Payment.equals("PayWithCash")) {
					valuePayment = "Thanh toán bằng tiền mặt"; 
				}else if(Payment.equals("PayWithBank")) {
					valuePayment = "Thanh toán bằng ngân hàng"; 
				}else if(Payment.equals("PayWithMomo")) {
					valuePayment = "Thanh toán bằng Momo"; 
				} 
				
				//Ngày thanh toán null 
				//Lấy mã phiếu 
				String BookingID = randomID(); 
				
				
				System.out.println("b1: " + BookingID);
				//Lấy mã chuyến
				String tripID = (String) session.getAttribute("tripID") + "";
				tripID = (tripID.equals("null")) ? "" : tripID;
				RailTripDAO rtDAO = new RailTripDAO(); 
				RailTrip rt = rtDAO.selectById(new RailTrip(tripID)); 
				//insert vô bảng booking 
				BookingDAO bDAO = new BookingDAO(); 
				Booking booking = new Booking(BookingID, customer, emp,formattedDate, valuePayment, formattedDate,"","", rt); 
				session.setAttribute("BookingID", BookingID);
				
				bDAO.insert(booking); 
				
				//Lấy mã toa 
				String carrID = (String) session.getAttribute("carrID") + "";
				carrID = (carrID.equals("null")) ? "" : carrID;
				
				CarriageDAO carDAO = new  CarriageDAO(); 
				Carriage carr = carDAO.selectById(new Carriage(carrID)); 
				
				String RailName = (String) session.getAttribute("RailName") + "";
				RailName = (RailName.equals("null")) ? "" : RailName;
				System.out.println("RailName: " + RailName);
				
				RailCarDAO rcDAO = new RailCarDAO(); 
				RailCar rc = rcDAO.selectByName(new RailCar("", RailName)); 
				System.out.println("Railcar " + rc);
				
				
				//Mỗi laanf chri đặt vé của 1 toa 
				//Lấy ra số ghế và số khoang
				int totalTicket =0; 
				String[] informations = (String[]) session.getAttribute("information");
				for (String string : informations) {
					int compartId = 0; 
					int chairID = 0; 
					System.out.println(string);
					String[] arrSub = string.split(" "); 
					for (int i = 0; i < arrSub.length; i++) {
						compartId = Integer.parseInt(arrSub[9]);
						chairID = Integer.parseInt(arrSub[12]);
					}
					//Tìm khoang
					  CompartmentDAO cmDAO = new CompartmentDAO(); 
					  Compartment comp = cmDAO.selectById(new Compartment(compartId)); 
//					    
//					//Tìm ghế
					  ChairDAO cDAO = new ChairDAO(); 
					  Chair chair = cDAO.selectById(new Chair(chairID)); 
					  BookingDetailsDAO bdDAO = new BookingDetailsDAO(); 
					  BookingDetails bookingD = new BookingDetails(booking, chair, comp, carr, rc); 
					  totalTicket += bdDAO.insert(bookingD); 
					}
				
				//LẤy tổng tiền
				BookingDetailsDAO dao = new BookingDetailsDAO(); 
				String totalMoney = dao.TotalMoney(booking.getBookingID()); 
				//Gửi email
				String messageEamil= "<!DOCTYPE html>"
						+ "<body>\r\n"
						+ "	Kính gửi quý Khách hàng,<br>\r\n"
						+ "\r\n"
						+ "	Xin trân trọng cảm ơn quý khách đã lựa chọn sử dung dịch vụ của Tổng công ty Đường Sắt Việt Nam.<br>\r\n"
						+ "	Chúng tôi xin thông báo quý khách đã thực hiện đặt vé thành công với thông tin như sau:<br><br>\r\n"
						+ "	\r\n"
						+ "	Mã đặt chỗ là: <b>" + booking.getBookingID() +"</b><br>\r\n"
						+ "	Tổng số vé: <b>" + totalTicket + "</b><br>\r\n"
						+ "	Tổng số tiền: <b>"+totalMoney+"</b><br>\r\n"
						+ "	\r\n"
						+ "	Quý khách vui lòng thực hiện giao dịch trả tiền mua vé tại các điểm giao dịch theo quy định của<br>\r\n"
						+ "	Tổng công ty Đường sắt Việt Nam (như: Tại nhà ga, tai các quầy giao dịch của ngân hàng, tại cây ATM<br>\r\n"
						+ "	hoặc các đại lý của TCT ĐSVN theo quy định) trước <b>"+booking.getRailTrip().getDeptDate()+"</b><br>\r\n"
						+ "	\r\n"
						+ "	Chú ý: Khi trả tiền xin vui lòng mang theo giấy tờ tùy thân bản gốc của toàn bộ hành khách đi tàu đã<br>\r\n"
						+ "	được sử dụng để mua vé cùng với mã thanh toán mà quý khách nhận được trong email này.<br><br>\r\n"
						+ "	\r\n"
						+ "	Xin vui lòng xem thông tin chi tiết tại trang web:<br>\r\n"
						+ "	https://dsvn.vn/#/thongtingiaodich?bookingCode=LKWG4P<br>\r\n"
						+ "	\r\n"
						+ "	Quý khách có thể thanh toán trả sau tại các điểm giao dịch ngân hàng VIB, các Bưu cục thuộc<br>\r\n"
						+ "	Bưu điện Việt Nam, các đại lý bán vé chính thức của Ngành đường sắt (danh sách đại lý, các điểm<br>\r\n"
						+ "	thanh toán được niêm yết trên website: saigonrailway.com.vn).<br>\r\n"
						+ "	\r\n"
						+ "	Đây là email gửi tự động. Xin vui lòng không trả lời email này.<br>\r\n"
						+ "	Quý khách có thể liên hệ với trung tâm hỗ trợ khách hàng 19006469 để được trợ giúp.<br>\r\n"
						+ "	Xin Trân trọng cảm ơn!<br>\r\n"
						+ "	\r\n"
						+ "	Tổng Công ty Đường Sắt Việt Nam.<br>\r\n"
						+ "</body>";
				
				util.Email emailClass = new util.Email(); 
				emailClass.sendEmail(Email, "[ĐSVN] Thông báo đặt vé thành công", messageEamil); 
				}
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

	private String randomID() {
		Random rd = new Random(1000); 
		int numrd = (int) (System.currentTimeMillis() + rd.nextInt()); 
		int sevenDigits = (int) (numrd % 10000000); 
		return sevenDigits +"";
	}
	
}
