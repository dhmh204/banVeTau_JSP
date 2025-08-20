package database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.DepartureStation;

public class DepartureStationDAO implements DAOInteface<DepartureStation> {

	@Override
	public ArrayList<DepartureStation> selectAll() {
		ArrayList<DepartureStation> ketQua = new ArrayList<DepartureStation>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM DepartureStation";
			PreparedStatement st = con.prepareStatement(sql);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String DeptStationID = rs.getString("DeptStationID");
				String DeptAddress = rs.getString("DeptAddress");

				DepartureStation ds = new DepartureStation(DeptStationID, DeptAddress);
				ketQua.add(ds);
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
	public DepartureStation selectById(DepartureStation t) {
		DepartureStation ketQua = new DepartureStation();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM DepartureStation where DeptStationID = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getDeptStationID());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String DeptStationID = rs.getString("DeptStationID");
				String DeptAddress = rs.getString("DeptAddress");
				ketQua = new DepartureStation(DeptStationID, DeptAddress);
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
	public int insert(DepartureStation t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "insert into DepartureStation(DeptStationID, DeptAddress)\r\n" + "values(?, ?)";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getDeptStationID());
			st.setString(2, t.getDeptAddress());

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
	public int insertAll(ArrayList<DepartureStation> arr) {
		int check = 0;
		for (DepartureStation departureStation : arr) {
			check += insert(departureStation);
		}

		return check;
	}

	@Override
	public int delete(DepartureStation t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "delete DepartureStation where DeptStationID =?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getDeptStationID());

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
	public int deleteAll(ArrayList<DepartureStation> arr) {
		int check = 0;
		for (DepartureStation departureStation : arr) {
			check += delete(departureStation);
		}

		return check;
	}

	@Override
	public int update(DepartureStation t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "update DepartureStation " + "set DeptAddress = ?"

					+ "where DeptStationID =?";
			PreparedStatement st = con.prepareStatement(sql);

			st.setString(2, t.getDeptStationID());
			st.setString(1, t.getDeptAddress());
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

	public DepartureStation checkExist(String t) {
		DepartureStation ketQua = null;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM DepartureStation where DeptAddress = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String DeptStationID = rs.getString("DeptStationID");
				String DeptAddress = rs.getString("DeptAddress");
				ketQua = new DepartureStation(DeptStationID, DeptAddress);
			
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
