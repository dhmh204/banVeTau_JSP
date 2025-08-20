package database;

import java.beans.Statement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.ArrivalStation;
import model.RailCar;
import model.RailTrip;
import model.RailTripDetails;
import model.RailwayRoute;
import model.RailTripDetails;

public class RailTripDetailsDAO implements DAOInteface<RailTripDetails> {

	@Override
	public ArrayList<RailTripDetails> selectAll() {
		ArrayList<RailTripDetails> ketQua = new ArrayList<RailTripDetails>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM RailTripDetails";
			PreparedStatement st = con.prepareStatement(sql);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String TripID = rs.getString("TripID");
				RailTripDAO rtDAO = new RailTripDAO();
				RailTrip rt = rtDAO.selectById(new RailTrip(TripID));

				String RailID = rs.getString("RailID");
				RailCarDAO rcDAO = new RailCarDAO();
				RailCar rc = rcDAO.selectById(new RailCar(RailID));

				RailTripDetails arr = new RailTripDetails(rt, rc);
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
	public RailTripDetails selectById(RailTripDetails t) {
		RailTripDetails ketQua = null;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM RailTripDetails where TripID = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getRailTrip().getTripID());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String TripID = rs.getString("TripID");
				RailTripDAO rtDAO = new RailTripDAO();
				RailTrip rt = rtDAO.selectById(new RailTrip(TripID));

				String RailID = rs.getString("RailID");
				RailCarDAO rcDAO = new RailCarDAO();
				RailCar rc = rcDAO.selectById(new RailCar(RailID));

				ketQua = new RailTripDetails(rt, rc);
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
	public int insert(RailTripDetails t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "insert into RailTripDetails(TripID, RailID)\r\n" + "values\r\n" + "	(?, ?)";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getRailTrip().getTripID());
			st.setString(2, t.getRailCar().getRailID());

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
	public int insertAll(ArrayList<RailTripDetails> arr) {
		int check = 0;
		for (RailTripDetails railTripDetails : arr) {
			check += insert(railTripDetails);
		}
		return check;
	}

	@Override
	public int delete(RailTripDetails t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "delete RailTripDetails where TripID =? and RailID =?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getRailTrip().getTripID());
			st.setString(2, t.getRailCar().getRailID());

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
	public int deleteAll(ArrayList<RailTripDetails> arr) {
		int check = 0;
		for (RailTripDetails railTripDetails : arr) {
			check += delete(railTripDetails);
		}
		return check;
	}

	@Override
	public int update(RailTripDetails t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "update RailTripDetails" + "set TripID = ? " + "where RailID =?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getRailTrip().getTripID());
			st.setString(2, t.getRailCar().getRailID());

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

	public ArrayList<RailTripDetails> selectAllRailTrip(String DeptAddress, String ArrAddress, String date) {
		ArrayList<RailTripDetails> ketQua = new ArrayList<RailTripDetails>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "select * \r\n"
					+ "from RailTrip rt, RailCar r, RailTripDetails rcd, RailwayRoute rr, ArrivalStation ar, DepartureStation  dp\r\n"
					+ "where rt.TripID = rcd.TripID and rcd.RailID = r.RailID and rr.RouteID  = rt.RouteID and ar.ArrStationID = rr.ArrStationID and dp.DeptStationID = rr.DeptStationID\r\n"
					+ "		and rt.DeptDate = ? and dp.DeptAddress = ? and ar.ArrAddress = ?";

			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, date);
			st.setString(2, DeptAddress);
			st.setString(3, ArrAddress);

		
			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {

				String TripID = rs.getString("TripID");
				RailTripDAO rtDAO = new RailTripDAO();
				RailTrip rt = rtDAO.selectById(new RailTrip(TripID));

				String RailID = rs.getString("RailID");
				RailCarDAO rcDAO = new RailCarDAO();
				RailCar rc = rcDAO.selectById(new RailCar(RailID));

				RailTripDetails arr = new RailTripDetails(rt, rc);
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
