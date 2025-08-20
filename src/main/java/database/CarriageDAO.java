package database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Carriage;
import model.RailCar;

public class CarriageDAO implements DAOInteface<Carriage> {

	@Override
	public ArrayList<Carriage> selectAll() {
		ArrayList<Carriage> ketQua = new ArrayList<Carriage>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM Carriage";
			PreparedStatement st = con.prepareStatement(sql);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String CarrID = rs.getString("CarrID");
				String RailID = rs.getString("RailID");
				RailCarDAO ticketDAO = new RailCarDAO();
				RailCar railCar = ticketDAO.selectById(new RailCar(RailID));
				String ServiceType = rs.getString("ServiceType");

				Carriage carr = new Carriage(CarrID, railCar, ServiceType);
				ketQua.add(carr);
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
	public Carriage selectById(Carriage t) {
		Carriage ketQua = null;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM Carriage where CarrID = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getCarrID());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String CarrID = rs.getString("CarrID");
				String RailID = rs.getString("RailID");
				RailCarDAO ticketDAO = new RailCarDAO();
				RailCar railCar = ticketDAO.selectById(new RailCar(RailID));

				String ServiceType = rs.getString("ServiceType");

				ketQua = new Carriage(CarrID, railCar, ServiceType);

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
	public int insert(Carriage t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "insert into Carriage(CarrID, RailID, ServiceType)\r\n" + "values\r\n" + "	(?, ? ,?)";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getCarrID());
			st.setString(2, t.getRailCar().getRailID());
			st.setString(3, t.getServiceType());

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
	public int insertAll(ArrayList<Carriage> arr) {
		int check = 0;
		for (Carriage carriage : arr) {
			check += insert(carriage);
		}
		return check;
	}

	@Override
	public int delete(Carriage t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "delete Carriage where CarrID =?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getCarrID());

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
	public int deleteAll(ArrayList<Carriage> arr) {
		int check = 0;
		for (Carriage carriage : arr) {
			check += delete(carriage);
		}
		return check;
	}

	@Override
	public int update(Carriage t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "update Carriage " + "set RailID = ?, " + "ServiceType = ? " + "where CarrID =?";
			PreparedStatement st = con.prepareStatement(sql);

			st.setString(3, t.getCarrID());
			st.setString(1, t.getRailCar().getRailID());
			st.setString(2, t.getServiceType());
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

	public ArrayList<Carriage> selectAllByRailName(String t) {
		ArrayList<Carriage> ketQua = new ArrayList<Carriage>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "select c.*, r.*\r\n" + "from Carriage c, RailCar r \r\n"
					+ "where c.RailID = r.RailID and r.RailName = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t);
			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String CarrID = rs.getString("CarrID");
				String RailID = rs.getString("RailID");
				RailCarDAO ticketDAO = new RailCarDAO();
				RailCar railCar = ticketDAO.selectById(new RailCar(RailID));

				String ServiceType = rs.getString("ServiceType");

				Carriage carr = new Carriage(CarrID, railCar, ServiceType);
				ketQua.add(carr);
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

//	public int TotalChair(String carrID, String tripID) {
//		int ketQua = 0;
//		try {
//			// Bước 1: tạo kết nối đến CSDL
//			Connection con = JDBCUtil.getConnection();
//
//			// Bước 2: tạo ra đối tượng statement
//			String sql = "declare @TongGhe table (CarrID varchar(7) , TripID varchar(7), tongGhe int)\r\n" + "\r\n"
//					+ "insert into @TongGhe\r\n" + "select	 ca.CarrID, rt.TripID, count(ca.CarrID) as SOLUONGGHE\r\n"
//					+ "from ChairDetails ch, Compartment c, CarriageDetails cd, Carriage ca, RailTrip rt\r\n"
//					+ "where ch.CompNum = c.CompNum and c.CompNum = cd.CompNum and cd.CarrID= ca.CarrID and rt.TripID = ch.TripID and ca.CarrID = ? and rt.TripID=?\r\n"
//					+ "group by  ca.CarrID, rt.TripID";
//			PreparedStatement st = con.prepareStatement(sql);
//			st.setString(1, carrID);
//			st.setString(1, tripID);
//
//			// Bước 3: thực thi câu lệnh SQL
//			System.out.println(sql);
//			ResultSet rs = st.executeQuery();
//
//			// Bước 4:
//			while (rs.next()) {
//				int 
//
//				break;
//			}
//
//			// Bước 5:
//			JDBCUtil.closeConnection(con);
//		} catch (SQLException e) {
//			e.printStackTrace();
//		} catch (ClassNotFoundException e) {
//			e.printStackTrace();
//		}
//
//		return ketQua;
//	}
	
	
	public int TotalChair(String CarrID, String TripID) {
		int ketQua = 0; 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "select	count(ca.CarrID) as SOLUONGGHE\r\n"
					+ "from ChairDetails ch, Compartment c, CarriageDetails cd, Carriage ca, RailTrip rt\r\n"
					+ "where ch.CompNum = c.CompNum and c.CompNum = cd.CompNum and cd.CarrID= ca.CarrID and rt.TripID = ch.TripID and ca.CarrID = ? and rt.TripID=?\r\n"
					+ "group by ca.CarrID";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, CarrID);
			st.setString(2, TripID);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				ketQua = rs.getInt("SOLUONGGHE"); 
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
}
