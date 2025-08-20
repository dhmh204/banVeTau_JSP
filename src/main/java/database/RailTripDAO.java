package database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.ArrivalStation;
import model.DepartureStation;
import model.RailCar;
import model.RailTrip;
import model.RailwayRoute;

public class RailTripDAO implements DAOInteface<RailTrip> {

	@Override
	public ArrayList<RailTrip> selectAll() {
		ArrayList<RailTrip> ketQua = new ArrayList<RailTrip>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM RailTrip";
			PreparedStatement st = con.prepareStatement(sql);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String TripID = rs.getString("TripID");
				String DeptTime = rs.getString("DeptTime");
				Date DeptDate = rs.getDate("DeptDate");
				
				String ArrTime = rs.getString("ArrTime");
				Date ArrDate = rs.getDate("ArrDate");
				
				String RouteID = rs.getString("RouteID"); 
				RailwayRouteDAO rd = new RailwayRouteDAO(); 
				RailwayRoute rr = rd.selectById(new RailwayRoute(RouteID)); 
				
				RailTrip rt = new RailTrip(TripID, DeptTime, DeptDate, ArrTime, ArrDate, rr); 
				ketQua.add(rt);
				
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
	public RailTrip selectById(RailTrip t) {
		RailTrip ketQua = null; 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM RailTrip where TripID = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getTripID());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String TripID = rs.getString("TripID");
				String DeptTime = rs.getString("DeptTime");
				Date DeptDate = rs.getDate("DeptDate");
				
				String ArrTime = rs.getString("ArrTime");
				Date ArrDate = rs.getDate("ArrDate");
				
				
				String RouteID = rs.getString("RouteID"); 
				RailwayRouteDAO rd = new RailwayRouteDAO(); 
				RailwayRoute rr = rd.selectById(new RailwayRoute(RouteID)); 
				ketQua = new RailTrip(TripID, DeptTime, DeptDate, ArrTime, ArrDate, rr);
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
	public int insert(RailTrip t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "insert into RailTrip(TripID, RouteID , DeptTime, DeptDate, ArrTime, ArrDate)\r\n"
					+ "values(?, ?, ?, ?, ?, ?, ?)" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getTripID());
			st.setString(2, t.getRailwayRoute().getRouteID());
			st.setString(3, t.getDeptTime());
			st.setDate(4, t.getDeptDate());
			st.setString(5, t.getArrTime());
			st.setDate(6, t.getArrDate());
			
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
	public int insertAll(ArrayList<RailTrip> arr) {
		int check=0; 
		for (RailTrip railTrip : arr) {
			check+=insert(railTrip); 
		}
		
		return check; 
	}

	@Override
	public int delete(RailTrip t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "delete RailTrip where TripID =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getTripID());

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
	public int deleteAll(ArrayList<RailTrip> arr) {
		int check=0;
		for (RailTrip railTrip : arr) {
			check+=delete(railTrip); 
		}
		return check;
	}

	@Override
	public int update(RailTrip t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "update RailTrip "
					+ "set RouteID = ?, "
					+ "DeptTime = ?, "
					+ "DeptDate =?, "
					+ "ArrTime = ?, "
					+ "ArrDate =?"
					+ "where TripID =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			
			st.setString(6, t.getTripID());
			st.setString(1, t.getRailwayRoute().getRouteID());
			st.setString(2, t.getDeptTime());
			st.setDate(3, t.getDeptDate());
			st.setString(4, t.getArrTime());
			st.setDate(5, t.getArrDate());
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
