package database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Customer;

public class CustomerDAO implements DAOInteface<Customer>{

	@Override
	public ArrayList<Customer> selectAll() {
		ArrayList<Customer> ketQua = new ArrayList<Customer>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM Customer";
			PreparedStatement st = con.prepareStatement(sql);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String CustID = rs.getString("CustID");
				String CustName = rs.getString("CustName");
				String CitizenID = rs.getString("CitizenID");
				String CustAddress = rs.getString("CustAddress");
				String TelNo = rs.getString("TelNo");
				String Email = rs.getString("Email");

				Customer Cus = new Customer(CustID, CustName, CitizenID, CustAddress, TelNo, Email); 
				ketQua.add(Cus); 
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
	public Customer selectById(Customer t) {
		Customer ketQua = new Customer(); 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM Customer where CustID = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getCustID());
			System.out.println("ID: "+ t.getCustID());
			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			
			// Bước 4:
			while (rs.next()) {
				System.out.println("Đang ở trong vòng lặp");
				String CustID = rs.getString("CustID");
				String CustName = rs.getString("CustName");
				String CitizenID = rs.getString("CitizenID");
				String CustAddress = rs.getString("CustAddress");
				String TelNo = rs.getString("TelNo");
				String Email = rs.getString("Email");
				
				ketQua = new Customer(CustID, CustName, CitizenID, CustAddress, TelNo, Email); 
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
	public int insert(Customer t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "insert into Customer(CustID, CustName, CitizenID, CustAddress, TelNo, Email)\r\n"
					+ "values(?, ?, ?, ?, ?, ?)" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getCustID());
			st.setString(2, t.getCustName());
			st.setString(3, t.getCitizenID());
			st.setString(4, t.getCustAddress());
			st.setString(5, t.getTelNo());
			st.setString(6, t.getEmail());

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
	public int insertAll(ArrayList<Customer> arr) {
		int check = 0;
		for (Customer customer : arr) {
			check+=insert(customer); 
		}

		return check;
	}

	@Override
	public int delete(Customer t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "delete Customer where CustID =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getCustID());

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
	public int deleteAll(ArrayList<Customer> arr) {
		int check=0; 
		for (Customer customer : arr) {
			check+=delete(customer); 
		}
		return check; 
	}

	@Override
	public int update(Customer t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "update Customer "
					+ "set CustName = ?, "
					+ "CitizenID = ?, "
					+ "CustAddress =?, "
					+ "TelNo = ?,"
					+ "Email = ?"
					+ "where CustID =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			
			st.setString(6, t.getCustID());
			st.setString(1, t.getCustName());
			st.setString(2, t.getCitizenID());
			st.setString(3, t.getCustAddress());
			st.setString(4, t.getTelNo());
			st.setString(5, t.getEmail());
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
	
	public Customer checkExistEmail(String t) {
		Customer ketQua = null; 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "select * from Customer where Email = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String CustID = rs.getString("CustID");
				String CustName = rs.getString("CustName");
				String CitizenID = rs.getString("CitizenID");
				
				String CustAddress = rs.getString("CustAddress");
				String TelNo = rs.getString("TelNo");
				String Email = rs.getString("Email");
				
				ketQua = new Customer(CustID, CustName, CitizenID, CustAddress, TelNo, Email); 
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
	public Customer checkExistCitizenID(String t) {
		Customer ketQua = null; 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "select * from Customer where CitizenID = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String CustID = rs.getString("CustID");
				String CustName = rs.getString("CustName");
				String CitizenID = rs.getString("CitizenID");
				
				String CustAddress = rs.getString("CustAddress");
				String TelNo = rs.getString("TelNo");
				String Email = rs.getString("Email");
				
				ketQua = new Customer(CustID, CustName, CitizenID, CustAddress, TelNo, Email); 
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
	public Customer checkExistTelNo(String t) {
		Customer ketQua = null; 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "select * from Customer where TelNo = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String CustID = rs.getString("CustID");
				String CustName = rs.getString("CustName");
				String CitizenID = rs.getString("CitizenID");
				
				String CustAddress = rs.getString("CustAddress");
				String TelNo = rs.getString("TelNo");
				String Email = rs.getString("Email");
				
				ketQua = new Customer(CustID, CustName, CitizenID, CustAddress, TelNo, Email); 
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
