package com.nit.dao;
import java.sql.*;

import com.nit.bean.CustomerBean;
public class CustomerDAO 
{
	public CustomerBean custValid(String userName,String passWord)
	{
		CustomerBean cb=null;
		try {
			Connection con =DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement("select * from cust_details where name=? and pword=?");
			ps.setString(1, userName);
			ps.setString(2, passWord);
			ResultSet rs = ps.executeQuery();
			if(rs.next())
			{
				cb=new CustomerBean();
				cb.setUserName(rs.getString(1));
				cb.setPassWord(rs.getString(2));
				cb.setFirstName(rs.getString(3));
				cb.setLastName(rs.getString(4));
				cb.setEmail(rs.getString(5));
				cb.setMobile(rs.getLong(6));
			}
			
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return cb;
	}

}
