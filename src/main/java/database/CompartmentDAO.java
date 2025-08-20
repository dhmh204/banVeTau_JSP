package database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Carriage;
import model.Compartment;

public class CompartmentDAO implements DAOInteface<Compartment>{

	@Override
	public ArrayList<Compartment> selectAll() {
		ArrayList<Compartment> ketQua = new ArrayList<Compartment>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM Compartment";
			PreparedStatement st = con.prepareStatement(sql);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				int CompNum = rs.getInt("CompNum");
				
				Compartment com = new Compartment(CompNum); 
				ketQua.add(com); 
				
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
	public Compartment selectById(Compartment t) {
		Compartment ketQua = new Compartment(); 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM Compartment where CompNum = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setInt(1, t.getCompNum());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				int CompNum = rs.getInt("CompNum");
				
				ketQua = new Compartment(CompNum); 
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
	public int insert(Compartment t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "insert into Compartment(CompNum, CarrID, QtySold, QtyEmpty)"
					+ "values(?)" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setInt(1, t.getCompNum());
			
			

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
	public int insertAll(ArrayList<Compartment> arr) {
		int check = 0; 
		for (Compartment compartment : arr) {
			check+=insert(compartment); 
		}
		return check;
	}

	@Override
	public int delete(Compartment t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "delete Compartment where CompNum =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setInt(1, t.getCompNum());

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
	public int deleteAll(ArrayList<Compartment> arr) {
		int check = 0; 
		for (Compartment compartment : arr) {
			check+=delete(compartment); 
		}
		return check;
	}

	@Override
	public int update(Compartment t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "update Compartment "
					+ "set CompNum = ?"
					+ "where CompNum =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			
			st.setInt(1, t.getCompNum());
			st.setInt(2, t.getCompNum());
			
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
	
	public ArrayList<Compartment> selectCompNum(String RailName, String CarrID) {
		ArrayList<Compartment> ketQua = new ArrayList<Compartment>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "select * \r\n"
					+ "from RailCar rc, Carriage ca, CarriageDetails cad, Compartment cpm\r\n"
					+ "where ca.CarrID = ca.CarrID and ca.CarrID = cad.CarrID and cpm.CompNum = cad.CompNum\r\n"
					+ "and rc.RailName = ? and ca.CarrID = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, RailName);
			st.setString(2, CarrID);
			
			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				int CompNum = rs.getInt("CompNum");
				
				Compartment com = new Compartment(CompNum); 
				ketQua.add(com); 
				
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
