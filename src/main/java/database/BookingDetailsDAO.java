package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;

import model.ArrivalStation;
import model.Booking;
import model.BookingDetails;
import model.Carriage;
import model.Chair;
import model.Compartment;
import model.RailCar;

public class BookingDetailsDAO implements DAOInteface<BookingDetails> {

	@Override
	public ArrayList<BookingDetails> selectAll() {
		ArrayList<BookingDetails> ketQua = new ArrayList<BookingDetails>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM BookingDetails";
			PreparedStatement st = con.prepareStatement(sql);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String BookingID = rs.getString("BookingID");
				BookingDAO bDAO = new BookingDAO();
				Booking b = bDAO.selectById(new Booking(BookingID));

				int ChairNum = rs.getInt("ChairNum");
				ChairDAO chDAO = new ChairDAO();
				Chair ch = chDAO.selectById(new Chair(ChairNum));

				int CompNum = rs.getInt("CompNum");
				CompartmentDAO comDAO = new CompartmentDAO();
				Compartment com = comDAO.selectById(new Compartment(CompNum));

				String CarrID = rs.getString("CarrID");
				CarriageDAO caDAO = new CarriageDAO();
				Carriage ca = caDAO.selectById(new Carriage(CarrID));

				String RailID = rs.getString("RailID");
				RailCarDAO raDAO = new RailCarDAO();
				RailCar ra = raDAO.selectById(new RailCar(RailID));

				BookingDetails arr = new BookingDetails(b, ch, com, ca, ra);
				ketQua.add(arr);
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
	public BookingDetails selectById(BookingDetails t) {
		BookingDetails ketQua = null;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM BookingDetails where BookingID = ?" + "and ChairNum = ? "
					+ "and CompNum = ? and " + "CarrID = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getBooking().getBookingID());
			st.setInt(2, t.getChair().getChairNum());
			st.setInt(3, t.getCompartment().getCompNum());
			st.setString(4, t.getCarriage().getCarrID());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String BookingID = rs.getString("BookingID");
				BookingDAO bDAO = new BookingDAO();
				Booking b = bDAO.selectById(new Booking(BookingID));

				int ChairNum = rs.getInt("ChairNum");
				ChairDAO chDAO = new ChairDAO();
				Chair ch = chDAO.selectById(new Chair(ChairNum));

				int CompNum = rs.getInt("CompNum");
				CompartmentDAO comDAO = new CompartmentDAO();
				Compartment com = comDAO.selectById(new Compartment(CompNum));

				String CarrID = rs.getString("CarrID");
				CarriageDAO caDAO = new CarriageDAO();
				Carriage ca = caDAO.selectById(new Carriage(CarrID));

				String RailID = rs.getString("RailID");
				RailCarDAO raDAO = new RailCarDAO();
				RailCar ra = raDAO.selectById(new RailCar(RailID));

				ketQua = new BookingDetails(b, ch, com, ca, ra);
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
	public int insert(BookingDetails t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "insert into BookingDetails(BookingID, ChairNum, CompNum, CarrID, RailID)\r\n" + "values\r\n"
					+ "	(?,?, ?, ?, ? )";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getBooking().getBookingID());
			st.setInt(2, t.getChair().getChairNum());
			st.setInt(3, t.getCompartment().getCompNum());
			st.setString(4, t.getCarriage().getCarrID());
			st.setString(5, t.getRailCar().getRailID());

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
	public int insertAll(ArrayList<BookingDetails> arr) {
		int check = 0;
		for (BookingDetails BookingDetails : arr) {
			check += insert(BookingDetails);
		}
		return check;
	}

	@Override
	public int delete(BookingDetails t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "delete BookingDetails where BookingID = ?" + "and ChairNum = ? " + "and CompNum = ? and "
					+ "CarrID = ?" + "and RailID = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getBooking().getBookingID());
			st.setInt(2, t.getChair().getChairNum());
			st.setInt(3, t.getCompartment().getCompNum());
			st.setString(4, t.getCarriage().getCarrID());
			st.setString(5, t.getRailCar().getRailID());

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
	public int deleteAll(ArrayList<BookingDetails> arr) {
		int check = 0;
		for (BookingDetails BookingDetails : arr) {
			check += delete(BookingDetails);
		}
		return check;
	}

	@Override
	public int update(BookingDetails t) {
		// TODO Auto-generated method stub
		return 0;
	}

	public ArrayList<BookingDetails> selectTicketsSold(String tripID, String RailName, int CompNum, String CarrID) {
		ArrayList<BookingDetails> ketQua = new ArrayList<BookingDetails>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "select * from Booking,  BookingDetails, RailCar, RailTripDetails \r\n"
					+ "where Booking.BookingID = BookingDetails.BookingID and BookingDetails.RAilID = RailCar.RailID \r\n"
					+ "and Booking.TripID = RailTripDetails.TripID and RailCar.RailID = RailTripDetails.RailID\r\n"
					+ "and Booking.TripID  = ? and RailCar.RailName = ? and BookingDetails.CompNum = ? "
					+ "and BookingDetails.CarrID = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, tripID);
			st.setString(2, RailName);
			st.setInt(3, CompNum);
			st.setString(4, CarrID);
			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String BookingID = rs.getString("BookingID");
				BookingDAO bDAO = new BookingDAO();
				Booking b = bDAO.selectById(new Booking(BookingID));

				int ChairNum = rs.getInt("ChairNum");
				ChairDAO chDAO = new ChairDAO();
				Chair ch = chDAO.selectById(new Chair(ChairNum));

				int CompNum2 = rs.getInt("CompNum");
				CompartmentDAO comDAO = new CompartmentDAO();
				Compartment com = comDAO.selectById(new Compartment(CompNum2));

				String CarrID2 = rs.getString("CarrID");
				CarriageDAO caDAO = new CarriageDAO();
				Carriage ca = caDAO.selectById(new Carriage(CarrID2));

				String RailID = rs.getString("RailID");
				RailCarDAO raDAO = new RailCarDAO();
				RailCar ra = raDAO.selectById(new RailCar(RailID));

				BookingDetails arr = new BookingDetails(b, ch, com, ca, ra);
				ketQua.add(arr);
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

	public ArrayList<BookingDetails> selectAllByBookingID(String t) {
		ArrayList<BookingDetails> ketQua = new ArrayList<BookingDetails>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM BookingDetails where BookingID =?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t);
			
			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String BookingID = rs.getString("BookingID");
				BookingDAO bDAO = new BookingDAO();
				Booking b = bDAO.selectById(new Booking(BookingID));

				int ChairNum = rs.getInt("ChairNum");
				ChairDAO chDAO = new ChairDAO();
				Chair ch = chDAO.selectById(new Chair(ChairNum));

				int CompNum = rs.getInt("CompNum");
				CompartmentDAO comDAO = new CompartmentDAO();
				Compartment com = comDAO.selectById(new Compartment(CompNum));

				String CarrID = rs.getString("CarrID");
				CarriageDAO caDAO = new CarriageDAO();
				Carriage ca = caDAO.selectById(new Carriage(CarrID));

				String RailID = rs.getString("RailID");
				RailCarDAO raDAO = new RailCarDAO();
				RailCar ra = raDAO.selectById(new RailCar(RailID));

				BookingDetails arr = new BookingDetails(b, ch, com, ca, ra);
				ketQua.add(arr);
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
	public String TotalMoney(String bookingID) {
		int ketQua = 0;
		String formattedNumber ="";
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "\r\n"
					+ "select b.BookingID,  sum(price) as TONGTIEN  \r\n"
					+ "from BookingDetails bd, Booking b, RailTrip rt, ChairDetails c\r\n"
					+ "where bd.BookingID = b.BookingID and b.TripID = rt.TripID and c.ChairNum = bd.ChairNum and c.CompNum = bd.CompNum  and c.TripID = rt.TripID and b.BookingID = ?\r\n"
					+ "group by b.BookingID";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, bookingID); 

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				ketQua = rs.getInt("TONGTIEN"); 
				break;
			}
			
			DecimalFormat decimalFormat = new DecimalFormat("#,### VNĐ");
			formattedNumber  = decimalFormat.format(ketQua);
				   
			
			// Bước 5:
			JDBCUtil.closeConnection(con);
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		return formattedNumber;

	}
}
