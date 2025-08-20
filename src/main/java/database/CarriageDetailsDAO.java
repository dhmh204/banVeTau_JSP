package database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Carriage;
import model.Chair;
import model.Compartment;
import model.CarriageDetails;

public class CarriageDetailsDAO implements DAOInteface<CarriageDetails>{

	@Override
	public ArrayList<CarriageDetails> selectAll() {
		ArrayList<CarriageDetails> ketQua = new ArrayList<CarriageDetails>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM CarriageDetails";
			PreparedStatement st = con.prepareStatement(sql);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				int CompNum = rs.getInt("CompNum");
				CompartmentDAO comDAO = new CompartmentDAO(); 
				Compartment comp = comDAO.selectById(new Compartment(CompNum)); 
				
				String CarrID = rs.getString("CarrID");
				CarriageDAO carDAO = new CarriageDAO(); 
				Carriage car = carDAO.selectById(new Carriage(CarrID)); 
				
				int QtySold = rs.getInt("QtySold");
				
				CarriageDetails comD = new CarriageDetails(comp, car, QtySold); 
				ketQua.add(comD);
			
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
	public CarriageDetails selectById(CarriageDetails t) {
	
	return null;
	}
	@Override
	public int insert(CarriageDetails t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "insert into CarriageDetails(CompNum, CarrID, QtySold)\r\n"
					+ "values\r\n"
					+ "	(?, ?, ? )" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setInt(1, t.getCompartment().getCompNum());
			st.setString(2, t.getCarriage().getCarrID()); 
			st.setInt(3, t.getQtySold());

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
	public int insertAll(ArrayList<CarriageDetails> arr) {
		int check=0; 
		for (CarriageDetails CarriageDetails : arr) {
			check+=insert(CarriageDetails);
		}
		return check; 
	}

	@Override
	public int delete(CarriageDetails t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "delete CarriageDetails where CompNum =? and CarrID =? " ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setInt(1, t.getCompartment().getCompNum());
			st.setString(2, t.getCarriage().getCarrID()); 
			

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
	public int deleteAll(ArrayList<CarriageDetails> arr) {
		int check=0;
		for (CarriageDetails CarriageDetails : arr) {
			check+=delete(CarriageDetails); 
		}
		return check;
	}

	@Override
	public int update(CarriageDetails t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "update CarriageDetails "
					+ "QtySold = ? "
					+ "where CompNum =? and CarrID = ?" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setInt(2, t.getCompartment().getCompNum());
			st.setString(3, t.getCarriage().getCarrID()); 
			st.setInt(1, t.getQtySold());
			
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
	
	
	public CarriageDetails selectByCompNum(CarriageDetails t){
		CarriageDetails ketQua = new CarriageDetails(); 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM CarriageDetails where CompNum = ? ";
			PreparedStatement st = con.prepareStatement(sql);
			st.setInt(1, t.getCompartment().getCompNum());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				int CompNum = rs.getInt("CompNum");
				CompartmentDAO comDAO = new CompartmentDAO(); 
				Compartment comp = comDAO.selectById(new Compartment(CompNum)); 
				
				String CarrID = rs.getString("CarrID");
				CarriageDAO carDAO = new CarriageDAO(); 
				Carriage car = carDAO.selectById(new Carriage(CarrID)); 
				
				int QtySold = rs.getInt("QtySold");
				ketQua = new CarriageDetails(comp, car, QtySold); 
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
	
	public CarriageDetails selectByCarrID(CarriageDetails t){
		CarriageDetails ketQua = new CarriageDetails(); 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM CarriageDetails where CarrID = ? ";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getCarriage().getCarrID());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				int CompNum = rs.getInt("CompNum");
				CompartmentDAO comDAO = new CompartmentDAO(); 
				Compartment comp = comDAO.selectById(new Compartment(CompNum)); 
				
				String CarrID = rs.getString("CarrID");
				CarriageDAO carDAO = new CarriageDAO(); 
				Carriage car = carDAO.selectById(new Carriage(CarrID)); 
				
				int QtySold = rs.getInt("QtySold");
				ketQua = new CarriageDetails(comp, car, QtySold); 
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
