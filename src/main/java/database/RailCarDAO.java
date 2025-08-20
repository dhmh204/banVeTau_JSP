package database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.RailCar;

public class RailCarDAO implements DAOInteface<RailCar> {

	@Override
	public ArrayList<RailCar> selectAll() {
		ArrayList<RailCar> ketQua = new ArrayList<RailCar>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM RailCar";
			PreparedStatement st = con.prepareStatement(sql);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String RailID = rs.getString("RailID");
				String RailName = rs.getString("RailName");
				
				RailCar rc = new RailCar(RailID, RailName); 
				ketQua.add(rc);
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
	public RailCar selectById(RailCar t) {
		RailCar ketQua = new RailCar(); 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM RailCar where railID = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getRailID());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String RailID = rs.getString("RailID");
				String RailName = rs.getString("RailName");
				ketQua = new RailCar(RailID, RailName); 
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
	public int insert(RailCar t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "insert into RailCar(RailID, RailName)\r\n"
					+ "values('?', ?)" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getRailID());
			st.setString(2, t.getRailName());
			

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
	public int insertAll(ArrayList<RailCar> arr) {
		int check =0; 
		for (RailCar railCar : arr) {
			check+=insert(railCar); 
		}
		return check;
	}

	@Override
	public int delete(RailCar t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "delete RailCar where RailID =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getRailID());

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
	public int deleteAll(ArrayList<RailCar> arr) {
		int check =0; 
		for (RailCar railCar : arr) {
			check+=delete(railCar); 
		}
		return check;
	}

	@Override
	public int update(RailCar t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "update RailCar "
					+ "set RailName = ?"
					+ "where RailID =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			
			st.setString(2, t.getRailID());
			st.setString(1, t.getRailName());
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
	
	public RailCar selectByName(RailCar t) {
		RailCar ketQua = null; 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "select * from RailCar where RailName = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getRailName());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String RailID = rs.getString("RailID");
				String RailName = rs.getString("RailName");
				ketQua = new RailCar(RailID, RailName); 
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


	public int chairTotal(String tripID, String Railname) {
		int ketQua = 0; 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "declare @TongGhe table (RailID varchar(7),  tongGhe int)\r\n"
					+ "\r\n"
					+ "insert into @TongGhe\r\n"
					+ "select	ca.RailID ,count(ca.CarrID) as SOLUONGGHE\r\n"
					+ "from ChairDetails ch, Compartment c, CarriageDetails cd, Carriage ca, RailTrip rt, RailCar rc\r\n"
					+ "where ch.CompNum = c.CompNum and c.CompNum = cd.CompNum and cd.CarrID= ca.CarrID and rt.TripID = ch.TripID and rt.TripID=? and rc.RailID = ca.RailID and rc.RailName = ?\r\n"
					+ "group by ca.CarrID, ca.RailID \r\n"
					+ "\r\n"
					+ "select RailID, sum(tongGhe) as TongGheCuaTau\r\n"
					+ "from @TongGhe \r\n"
					+ "group by RailID";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, tripID);
			st.setString(2, Railname);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				ketQua = rs.getInt("TongGheCuaTau");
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
	
	public int chairSoldOut(String tripID, String Railname) {
		int ketQua = 0; 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "select  RailName,count(rc.RailID) as SOLUONGGHEDABAN\r\n"
					+ "from BookingDetails bd, Booking b, RailTrip rt, RailCar rc \r\n"
					+ "where bd.BookingID = b.BookingID and b.TripID = rt.TripID and bd.RailID = rc.RailID and  RailName = ? and b.TripID = ? \r\n"
					+ "group by RailName\r\n"
					+ "";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, Railname);
			st.setString(2, tripID);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				ketQua = rs.getInt("SOLUONGGHEDABAN");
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
	
	public int chairEmpty(String tripID, String Railname) {
		return chairTotal(tripID, Railname) - chairSoldOut(tripID, Railname); 
	}
	
	}
	

