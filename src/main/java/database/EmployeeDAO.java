package database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Customer;
import model.Employee;


public class EmployeeDAO implements DAOInteface<Employee> {

	@Override
	public ArrayList<Employee> selectAll() {
		ArrayList<Employee> ketQua = new ArrayList<Employee>();
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM Employee";
			PreparedStatement st = con.prepareStatement(sql);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String EmpID = rs.getString("EmpID");
				String EmpName = rs.getString("EmpName");
				String CitizenID = rs.getString("CitizenID");
				String Position = rs.getString("Position");
				String EmpPass = rs.getString("EmpPass");
				String EmpAddress = rs.getString("EmpAddress");
				String TelNo = rs.getString("TelNo");
				String Email = rs.getString("Email");
				Employee emp = new Employee(EmpID, EmpName, CitizenID, Position, EmpPass, EmpAddress, TelNo, Email); 
				ketQua.add(emp); 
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
	public Employee selectById(Employee t) {
		Employee ketQua = new Employee(); 
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM Employee where EmpID = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getEmpID());

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				String EmpID = rs.getString("EmpID");
				String EmpName = rs.getString("EmpName");
				String CitizenID = rs.getString("CitizenID");
				String Position = rs.getString("Position");
				String EmpPass = rs.getString("EmpPass");
				String EmpAddress = rs.getString("EmpAddress");
				String TelNo = rs.getString("TelNo");
				String Email = rs.getString("Email");
				ketQua = new Employee(EmpID, EmpName, CitizenID, Position, EmpPass, EmpAddress, TelNo, Email) ; 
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
	public int insert(Employee t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "insert into Employee(EmpID, EmpName, CitizenID, Position, EmpPass, EmpAddress, TelNo, Email) \r\n"
					+ "values (?, ?, ?, ?, ?, ?, ?, ?)";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getEmpID());
			st.setString(2, t.getEmpName());
			st.setString(3, t.getCitizenID());
			st.setString(4, t.getPosition());
			st.setString(5, t.getEmpPass());
			st.setString(6, t.getEmpAddress());
			st.setString(7, t.getTelNo());
			st.setString(8, t.getEmail());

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
	public int insertAll(ArrayList<Employee> arr) {
		int check=0; 
		for (Employee employee : arr) {
			check+=insert(employee); 
		}
		return check;
	}

	@Override
	public int delete(Employee t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "delete Employee where EmpID =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getEmpID());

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
	public int deleteAll(ArrayList<Employee> arr) {
		int check=0; 
		for (Employee employee : arr) {
			check+=delete(employee); 
		}
		return check;
	}

	@Override
	public int update(Employee t) {
		int check = 0;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "update Employee"
					+ "set EmpName = ?, "
					+ "CitizenID = ?, "
					+ "Position =?, "
					+ "EmpPass = ?, "
					+ "EmpAddress = ?, "
					+ "TelNo = ?, "
					+ "Email = ?"
					+ "where EmpID =?" ;
			PreparedStatement st = con.prepareStatement(sql);
			
			st.setString(8, t.getEmpID());
			st.setString(1, t.getEmpName());
			st.setString(2, t.getCitizenID());
			st.setString(3, t.getPosition());
			st.setString(4, t.getEmpPass());
			st.setString(5, t.getEmpAddress());
			st.setString(6, t.getTelNo());
			st.setString(7, t.getEmail());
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
