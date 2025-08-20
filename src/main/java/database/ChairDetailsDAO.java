package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.ArrivalStation;
import model.Chair;
import model.ChairDetails;
import model.Compartment;
import model.RailTrip;

public class ChairDetailsDAO implements DAOInteface<ChairDetails>{

	@Override
	public ArrayList<ChairDetails> selectAll() {
		ArrayList<ChairDetails> ketQua = new ArrayList<ChairDetails>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM ChairDetails";
			PreparedStatement st = con.prepareStatement(sql);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				int CompNum = rs.getInt("CompNum");
				CompartmentDAO cpDAO = new CompartmentDAO(); 
				Compartment cm = cpDAO.selectById(new Compartment(CompNum)); 
				
				int ChairNum = rs.getInt("ChairNum");
				ChairDAO cDAO = new ChairDAO(); 
				Chair c = cDAO.selectById(new  Chair(ChairNum));
				
				int FloorNum = rs.getInt("FloorNum");
				float Price = rs.getFloat("Price");
				
				String TripID = rs.getString("TripID");
				RailTripDAO rtDAO = new RailTripDAO(); 
				RailTrip rt = rtDAO.selectById(new  RailTrip(TripID));
				
				
				ChairDetails arr = new ChairDetails(cm, c, FloorNum, Price, rt); 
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
	public ChairDetails selectById(ChairDetails t) {
		ChairDetails ketQua = new ChairDetails(); 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM ChairDetails where CompNum = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setInt(1, t.getCompartment().getCompNum());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				int CompNum = rs.getInt("CompNum");
				CompartmentDAO cpDAO = new CompartmentDAO(); 
				Compartment cm = cpDAO.selectById(new Compartment(CompNum)); 
				
				int ChairNum = rs.getInt("ChairNum");
				ChairDAO cDAO = new ChairDAO(); 
				Chair c = cDAO.selectById(new  Chair(ChairNum));
				
				int FloorNum = rs.getInt("FloorNum");
				float Price = rs.getFloat("Price");
				
				String TripID = rs.getString("TripID");
				RailTripDAO rtDAO = new RailTripDAO(); 
				RailTrip rt = rtDAO.selectById(new  RailTrip(TripID));
				
				
				ketQua  = new ChairDetails(cm, c, FloorNum, Price, rt); 
			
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
	public int insert(ChairDetails t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "insert into ChairDetails(CompNum, ChairNum, FloorNum, Price, TripID)\r\n"
					+ "values\r\n"
					+ "	(?, ?, ?, ?, ?)" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setInt(1, t.getCompartment().getCompNum());
			st.setInt(2, t.getChair().getChairNum());
			st.setInt(3, t.getFloorNum());
			st.setFloat(4, t.getPrice());
			st.setString(5, t.getRailTrip().getTripID());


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
	public int insertAll(ArrayList<ChairDetails> arr) {
		int check= 0; 
		for (ChairDetails chairDetails : arr) {
			check+=insert(chairDetails); 
		}
		return check; 
	}

	@Override
	public int delete(ChairDetails t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "delete ChairDetails where CompNum =? and ChairNum =? " ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setInt(1, t.getCompartment().getCompNum());
			st.setInt(2, t.getChair().getChairNum());
			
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
	public int deleteAll(ArrayList<ChairDetails> arr) {
		int check=0;
		for (ChairDetails chairDetails : arr) {
			check+=delete(chairDetails); 
		}
		return check;
	}

	@Override
	public int update(ChairDetails t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "update ChairDetails "
					+ "set FloorNum = ?, "
					+ "Price = ?, "
					+ "TripID = ?"
					+ "where CompNum =? and ChairNum = ?" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setInt(4, t.getCompartment().getCompNum());
			st.setInt(5, t.getChair().getChairNum());
			st.setInt(1, t.getFloorNum());
			st.setFloat(2, t.getPrice());
			st.setString(3, t.getRailTrip().getTripID());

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

	public ArrayList<ChairDetails> selectAllByCarraige(String tripID, String RailName, int CompNum, String CarrID ) {
		ArrayList<ChairDetails> ketQua = new ArrayList<ChairDetails>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "select *\r\n"
					+ "from ChairDetails c, Compartment com, CarriageDetails cd, Carriage ca, RailCar rc, RailTrip rt\r\n"
					+ "where c.CompNum = com.CompNum and c.TripID = RT.TripID and com.CompNum = cd.CompNum and cd.CarrID = ca.CarrID and ca.RailID = rc.RailID\r\n"
					+ "and rt.TripID = ? and rc.RailName = ? and com.CompNum = ? and ca.CarrID = ?";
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
				int CompNum2 = rs.getInt("CompNum");
				CompartmentDAO cpDAO = new CompartmentDAO(); 
				Compartment cm = cpDAO.selectById(new Compartment(CompNum2)); 
				
				int ChairNum = rs.getInt("ChairNum");
				ChairDAO cDAO = new ChairDAO(); 
				Chair c = cDAO.selectById(new  Chair(ChairNum));
				
				int FloorNum = rs.getInt("FloorNum");
				float Price = rs.getFloat("Price");
				
				String TripID = rs.getString("TripID");
				RailTripDAO rtDAO = new RailTripDAO(); 
				RailTrip rt = rtDAO.selectById(new  RailTrip(TripID));
				
				
				ChairDetails arr = new ChairDetails(cm, c, FloorNum, Price, rt); 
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

}
