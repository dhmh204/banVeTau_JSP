package database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.ArrivalStation;
import model.DepartureStation;

public class ArrivalStationDAO implements DAOInteface<ArrivalStation> {

	@Override
	public ArrayList<ArrivalStation> selectAll() {
		ArrayList<ArrivalStation> ketQua = new ArrayList<ArrivalStation>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM ArrivalStation";
			PreparedStatement st = con.prepareStatement(sql);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String ArrStationID = rs.getString("ArrStationID");
				String ArrAddress = rs.getString("ArrAddress");
				
				ArrivalStation arr = new ArrivalStation(ArrStationID, ArrAddress); 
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
	public ArrivalStation selectById(ArrivalStation t) {
		ArrivalStation ketQua = new ArrivalStation(); 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM ArrivalStation where ArrStationID = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getArrStationID());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String ArrStationID = rs.getString("ArrStationID");
				String ArrAddress = rs.getString("ArrAddress");
				
				ketQua = new ArrivalStation(ArrStationID, ArrAddress); 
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
	public int insert(ArrivalStation t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "insert into ArrivalStation(ArrStationID, ArrAddress)\r\n"
					+ "values(?, ?)" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getArrStationID());
			st.setString(2, t.getArrAddress());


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
	public int insertAll(ArrayList<ArrivalStation> arr) {
		int check= 0; 
		for (ArrivalStation arrivalStation : arr) {
			check+=insert(arrivalStation); 
		}
		return check; 
	}

	@Override
	public int delete(ArrivalStation t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "delete ArrivalStation where ArrStationID =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getArrStationID());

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
	public int deleteAll(ArrayList<ArrivalStation> arr) {
		int check=0;
		for (ArrivalStation arrivalStation : arr) {
			check+=delete(arrivalStation); 
		}
		return check;
	}

	@Override
	public int update(ArrivalStation t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "update ArrivalStation "
					+ "set ArrAddress = ?"
					+ "where ArrStationID =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(2, t.getArrStationID());
			st.setString(1, t.getArrAddress());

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
	//Kiểm tra xem ga đi có tồn tại không?
	public ArrivalStation checkExist(String t ) {
		ArrivalStation ketQua =null; 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM ArrivalStation where ArrAddress = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String ArrStationID = rs.getString("ArrStationID");
				String ArrAddress = rs.getString("ArrAddress");
				
				ketQua = new ArrivalStation(ArrStationID, ArrAddress); 
			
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



