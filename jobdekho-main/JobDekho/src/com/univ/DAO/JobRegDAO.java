package com.univ.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;
import com.univ.DB.DBConnection;
import com.univ.DTO.JobRegDTO;

public class JobRegDAO {
	
	public int insert (JobRegDTO t1) {
		int x=0;
	
		try {
			
			Connection con1 = DBConnection.getConn();
			PreparedStatement ps = con1.prepareStatement
		("insert into userreg (uname,city,umob,email,stream,edu,unm,pw)values(?,?,?,?,?,?,?,?)");
			
			ps.setString(1, t1.getUName());
			ps.setString(2, t1.getCity());
			ps.setInt(3, t1.getUMob());
			ps.setString(4, t1.getEmail());
			ps.setString(5, t1.getStream());
			ps.setString(6, t1.getEdu());
			ps.setString(7, t1.getUnm());
			ps.setString(8, t1.getPw());
			
			x = ps.executeUpdate();
			
		}catch(Exception tt) {
			System.out.println(tt);
		}
		
		
		return x;
	}
	
	public List checkLogin(JobRegDTO t1) {
		List lt = null;
		
		try {
			
			Connection con1 = DBConnection.getConn();
			PreparedStatement ps = con1.prepareStatement("select * from userreg where unm=? AND pw=?");
			
			ps.setString(1, t1.getUnm());
			ps.setString(2, t1.getPw());
			
			
			ResultSet rs = ps.executeQuery();
			
			
			if(rs.next()) {
				
				lt = new ArrayList();
				lt.add(rs.getInt(1));
				lt.add(rs.getString(2));
				lt.add(rs.getString(3));
				lt.add(rs.getInt(4));
				lt.add(rs.getString(5));
				lt.add(rs.getString(6));
				lt.add(rs.getString(7));
				lt.add(rs.getString(8));
				lt.add(rs.getString(9));
			
			}
			
		}catch(Exception tt) {
			System.out.println(tt);
		}
		return lt;
	}
	
	
	
	public ArrayList UsersData(JobRegDTO t1) {
		ArrayList<JobRegDTO> userList = new ArrayList<>();
		
		try {
			
			Connection con1 = DBConnection.getConn();
			PreparedStatement ps = con1.prepareStatement("select * from userreg");
			
			
			
			ResultSet rs = ps.executeQuery();
			
			
			while(rs.next()) {
				JobRegDTO dt = new JobRegDTO();
				
				dt.setUid(rs.getInt(1));
				dt.setUName(rs.getString(2));
				dt.setCity(rs.getString(3));
				dt.setUMob(rs.getInt(4));
				dt.setEmail(rs.getString(5));
				dt.setStream(rs.getString(6));
				dt.setEdu(rs.getString(7));
				dt.setUnm(rs.getString(8));
				dt.setPw(rs.getString(9));
				userList.add(dt);
			
			}
			
		}catch(Exception tt) {
			System.out.println(tt);
		}
		
		return userList;
	}
	
	
	public int UpdatePw (JobRegDTO t1) {
		int x=0;
	
		try {
			
			Connection con1 = DBConnection.getConn();
			PreparedStatement ps = con1.prepareStatement
		("UPDATE userreg SET pw =? where unm=?  ");
//			ps.setString(1, t1.getUName());
//			ps.setString(2, t1.getCity());
//			ps.setInt(3, t1.getUMob());
//			ps.setString(4, t1.getEmail());
//			ps.setString(5, t1.getStream());
//			ps.setString(6, t1.getEdu());
//			ps.setString(7, t1.getUnm());
			ps.setString(1, t1.getPw());
			
			
			x = ps.executeUpdate();
			
		}catch(Exception tt) {
			System.out.println(tt);
		}
		
		
		return x;
	}
	
}
