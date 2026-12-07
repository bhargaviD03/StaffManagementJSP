package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.StaffModel;

public class StaffService {
	String insert = "insert into Staff(staffid,staffname,staffrole,staffemail,staffpassword)"
			+ "value(?,?,?,?,?)";

	DbConnection db = new DbConnection();
	Connection conn= db.dbConnection();
	
	public String StaffRegister(StaffModel register) {
		String Result= null;
	try {
		PreparedStatement ps = conn.prepareStatement(insert);
		ps.setString(1,register.getStaffid());
		ps.setString(2,register.getStaffname());
		ps.setString(3,register.getStaffrole());
		ps.setString(4,register.getStaffemail());
		ps.setString(5,register.getStaffpassword());
		int row = ps.executeUpdate();
		if(row==1) {
			System.out.println("Staff registration is successful");
			Result ="Staff of "+" "+register.getStaffid()+" "+"registered successfully";
		}
		
	}catch(SQLException e) {
		System.out.println(e.getMessage());
		Result="Staff registration is failed";
	}
	return Result;
	}	
	
	String select = "select * from Staff where staffid=? and staffpassword=?";
	public String StaffLogin(StaffModel register) {
		String result= null;
		try {
			PreparedStatement ps = conn.prepareStatement(select);
			ps.setString(1,register.getStaffid());
			ps.setString(2,register.getStaffpassword());
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				System.out.println("Staff Login is successful");
				result ="Staff of "+" "+register.getStaffid()+" "+"login successfully";
			}
			
		}catch(SQLException e) {
			System.out.println(e.getMessage());
			result="Staff login is failed";
		}
		return result;
	}
}
