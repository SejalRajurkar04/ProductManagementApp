package com.nit.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.nit.bean.AdminBean;

public class AdminLoginDao {

	public AdminBean login(String Name, String pWord) {
		AdminBean ab=null;
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("select * from admin_info where name=? and pword=?");
			ps.setString(1, Name);
			ps.setString(2, pWord);
			ResultSet rs = ps.executeQuery();
			if(rs.next())
			{
				ab=new AdminBean(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getLong(6));
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return ab;
		
	}

}
