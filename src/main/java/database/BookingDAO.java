package database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Booking;
import model.Booking;
import model.Carriage;
import model.Compartment;
import model.Customer;
import model.Employee;
import model.RailTrip;

public class BookingDAO implements DAOInteface<Booking> {

	@Override
	public ArrayList<Booking> selectAll() {
		ArrayList<Booking> ketQua = new ArrayList<Booking>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM Booking";
			PreparedStatement st = con.prepareStatement(sql);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String BookingID = rs.getString("BookingID");
				String CustID = rs.getString("CustID");
				CustomerDAO cusDAO = new CustomerDAO(); 
				Customer cus = cusDAO.selectById(new Customer(CustID));
				
				String EmpID = rs.getString("EmpID");
				EmployeeDAO empDAO = new EmployeeDAO(); 
				Employee emp = empDAO.selectById(new Employee(EmpID));
			
				String BookingDate = rs.getString("BookingDate");
				String PayMethod = rs.getString("PayMethod");
				String PayDate = rs.getString("PayDate");
				String Note = rs.getString("Note");
				String StatusBKD = rs.getString("StatusBKD");
				
				String TripID = rs.getString("TripID");
				RailTripDAO rtDAO = new RailTripDAO(); 
				RailTrip rt = rtDAO.selectById(new RailTrip(TripID));
				
				Booking bookingD =new Booking(BookingID, cus, emp, BookingDate, PayMethod, PayDate, Note, StatusBKD, rt);  
				ketQua.add(bookingD); 
			}

			// Bước 5:
			JDBCUtil.closeConnection(con);
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		return ketQua;
	}

	@Override
	public Booking selectById(Booking t) {
		Booking ketQua = null; 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM Booking where BookingID = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getBookingID());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String BookingID = rs.getString("BookingID");
				String CustID = rs.getString("CustID");
				CustomerDAO cusDAO = new CustomerDAO(); 
				Customer cus = cusDAO.selectById(new Customer(CustID));
				
				String EmpID = rs.getString("EmpID");
				EmployeeDAO empDAO = new EmployeeDAO(); 
				Employee emp = empDAO.selectById(new Employee(EmpID));
			
				String BookingDate = rs.getString("BookingDate");
				String PayMethod = rs.getString("PayMethod");
				String PayDate = rs.getString("PayDate");
				String Note = rs.getString("Note");
				String StatusBKD = rs.getString("StatusBKD");
				
				String TripID = rs.getString("TripID");
				RailTripDAO rtDAO = new RailTripDAO(); 
				RailTrip rt = rtDAO.selectById(new RailTrip(TripID));
				
				
				
				ketQua = new Booking(BookingID, cus, emp, BookingDate, PayMethod, PayDate, Note, StatusBKD, rt);  ;
				break; 
			}

			// Bước 5:
			JDBCUtil.closeConnection(con);
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		return ketQua;
	}


	@Override
	public int insert(Booking t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "insert into Booking(BookingID, CustID, EmpID,  BookingDate, PayMethod, PayDate, Note, StatusBKD, TripID)\r\n"
					+ "values	\r\n"
					+ "	(?, ?, ?, ?,?, ?,?,?, ?)";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getBookingID());
			st.setString(2, t.getCust().getCustID());
			st.setString(3, t.getEmp().getEmpID());
			st.setString(4, t.getBookingDate());
			st.setString(5, t.getPayMethod());
			st.setString(6, t.getPayDate());
			st.setString(7, t.getNote());
			st.setString(8, t.getStatusBKD());
			st.setString(9, t.getRailTrip().getTripID());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			check = st.executeUpdate();
			// Bước 4:
			System.out.println("Bạn đã thực thi: " + sql);
			System.out.println("Có " + check + " dòng bị thay đổi!");
			// Bước 5:
			JDBCUtil.closeConnection(con);
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		return check;
	}

	@Override
	public int insertAll(ArrayList<Booking> arr) {
		int check = 0; 
		for (Booking Booking : arr) {
			check+=insert(Booking); 
		}
		return check;
	}

	@Override
	public int delete(Booking t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "delete Booking where BookingID =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getBookingID());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			check = st.executeUpdate();
			// Bước 4:
			System.out.println("Bạn đã thực thi: " + sql);
			System.out.println("Có " + check + " dòng bị thay đổi!");
			// Bước 5:
			JDBCUtil.closeConnection(con);
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		return check;
	}

	@Override
	public int deleteAll(ArrayList<Booking> arr) {
		int check=0; 
		for (Booking Booking : arr) {
			check += delete(Booking); 
		}
		return check;
	}

	@Override
	public int update(Booking t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "update Booking "
					+ "set CustID = ?,"
					+ "EmpID = ?,"
					+ "BookingDate = ?,"
					+ "PayMethod = ?,"
					+ "PayDate = ?,"
					+ "Note = ?,"
					+ "StatusBKD = ?,"
					+ "TripID = ?"
					+ "where BookingID =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			
			st.setString(9, t.getBookingID());
			st.setString(1, t.getCust().getCustID());
			st.setString(2, t.getEmp().getEmpID());
			st.setString(3, t.getBookingDate());
			st.setString(4, t.getPayMethod());
			st.setString(5, t.getPayDate());
			st.setString(6, t.getNote());
			st.setString(7, t.getStatusBKD());
			st.setString(8, t.getRailTrip().getTripID());
			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			check = st.executeUpdate();
			// Bước 4:
			System.out.println("Bạn đã thực thi: " + sql);
			System.out.println("Có " + check + " dòng bị thay đổi!");
			// Bước 5:
			JDBCUtil.closeConnection(con);
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return check;
	}

}
