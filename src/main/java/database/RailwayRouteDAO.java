package database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.ArrivalStation;
import model.DepartureStation;
import model.RailTrip;
import model.RailwayRoute;

public class RailwayRouteDAO implements DAOInteface<RailwayRoute>{

	@Override
	public ArrayList<RailwayRoute> selectAll() {
		ArrayList<RailwayRoute> ketQua = new ArrayList<RailwayRoute>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM RailwayRoute";
			PreparedStatement st = con.prepareStatement(sql);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String RouteID = rs.getString("RouteID");
				
				String DeptStationID = rs.getString("DeptStationID");
				DepartureStationDAO dpDAO = new DepartureStationDAO(); 
				DepartureStation dp = dpDAO.selectById(new DepartureStation(DeptStationID)); 
				
				String ArrStationID = rs.getString("ArrStationID");
				ArrivalStationDAO asDAO = new ArrivalStationDAO(); 
				ArrivalStation as = asDAO.selectById(new ArrivalStation(ArrStationID));
				
				RailwayRoute rr = new RailwayRoute(RouteID, dp, as); 
				ketQua.add(rr); 
				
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
	public RailwayRoute selectById(RailwayRoute t) {
		RailwayRoute ketQua = new RailwayRoute(); 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM RailwayRoute where RouteID = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getRouteID());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String RouteID = rs.getString("RouteID");
				
				String DeptStationID = rs.getString("DeptStationID");
				DepartureStationDAO dpDAO = new DepartureStationDAO(); 
				DepartureStation dp = dpDAO.selectById(new DepartureStation(DeptStationID)); 
				
				String ArrStationID = rs.getString("ArrStationID");
				ArrivalStationDAO asDAO = new ArrivalStationDAO(); 
				ArrivalStation as = asDAO.selectById(new ArrivalStation(ArrStationID));
				
				ketQua = new RailwayRoute(RouteID,  dp, as); 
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
	public int insert(RailwayRoute t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "insert into RailwayRoute(RouteID, DeptStationID, ArrStationID)\r\n"
					+ "values(?, ?, ?, ?)" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getRouteID());
			st.setString(2, t.getDepartureStation().getDeptStationID());
			st.setString(3, t.getArrivalStation().getArrStationID());
			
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
	public int insertAll(ArrayList<RailwayRoute> arr) {
		int check=0; 
		for (RailwayRoute railwayRoute : arr) {
			check+=insert(railwayRoute); 
		}
		
		return check;
	}

	@Override
	public int delete(RailwayRoute t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "delete RailwayRoute where RouteID =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getRouteID());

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
	public int deleteAll(ArrayList<RailwayRoute> arr) {
		int check=0; 
		for (RailwayRoute railwayRoute : arr) {
			check+=delete(railwayRoute); 
		}
		
		return check;
	}

	@Override
	public int update(RailwayRoute t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "update RailwayRoute "
					+ "set "
					+ "DeptStationID = ?, "
					+ "ArrStationID =?"
					+ "where RouteID =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			
			st.setString(3, t.getRouteID());
			st.setString(1, t.getDepartureStation().getDeptStationID());
			st.setString(2, t.getArrivalStation().getArrStationID());
			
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
	
	public RailwayRoute checkRailwayRoute(RailwayRoute t)
	{
		RailwayRoute ketQua =null; 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "	select rr.*, dp.*, a.*\r\n"
					+ "	from RailwayRoute rr, DepartureStation dp, ArrivalStation a\r\n"
					+ "	where rr.DeptStationID = dp.DeptStationID and a.ArrStationID = rr.ArrStationID"
					+ " and ArrAddress = ? and DeptAddress = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getArrivalStation().getArrAddress());
			st.setString(2, t.getDepartureStation().getDeptAddress());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String RouteID = rs.getString("RouteID");
				
				
				String DeptStationID = rs.getString("DeptStationID");
				DepartureStationDAO dpDAO = new DepartureStationDAO(); 
				DepartureStation dp = dpDAO.selectById(new DepartureStation(DeptStationID)); 
				
				String ArrStationID = rs.getString("ArrStationID");
				ArrivalStationDAO asDAO = new ArrivalStationDAO(); 
				ArrivalStation as = asDAO.selectById(new ArrivalStation(ArrStationID));
				
				ketQua = new RailwayRoute(RouteID,  dp, as); 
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
