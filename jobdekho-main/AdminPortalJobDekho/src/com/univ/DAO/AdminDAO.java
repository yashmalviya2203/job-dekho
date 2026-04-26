package com.univ.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;
import com.univ.DB.DBConnection;
import com.univ.DTO.AdminLoginDTO;


public class AdminDAO {
	
	
	
	
//	public ArrayList UsersData(JobRegDTO t1) {
//		ArrayList<JobRegDTO> userList = new ArrayList<>();
//		
//		try {
//			
//			Connection con1 = DBConnection.getConn();
//			PreparedStatement ps = con1.prepareStatement("select * from userreg");
//			
//			
//			
//			ResultSet rs = ps.executeQuery();
//			
//			
//			while(rs.next()) {
//				JobRegDTO dt = new JobRegDTO();
//				
//				dt.setUid(rs.getInt(1));
//				dt.setUName(rs.getString(2));
//				dt.setCity(rs.getString(3));
//				dt.setUMob(rs.getInt(4));
//				dt.setEmail(rs.getString(5));
//				dt.setStream(rs.getString(6));
//				dt.setEdu(rs.getString(7));
//				dt.setUnm(rs.getString(8));
//				dt.setPw(rs.getString(9));
//				userList.add(dt);
//			
//			}
//			
//		}catch(Exception tt) {
//			System.out.println(tt);
//		}
//		
//		return userList;
//	}
//	
	
	
	
	
	
	public List checkAdminLogin(AdminLoginDTO t2) {
		List lt = null;
		
		try {
			
			Connection con1 = DBConnection.getConn();
			PreparedStatement ps = con1.prepareStatement("select * from admin where unm=? AND pw=?");
			
			ps.setString(1, t2.getUnm());
			ps.setString(2, t2.getPw());
			
			
			ResultSet rs = ps.executeQuery();
			
			
			if(rs.next()) {
				
				lt = new ArrayList();
//				lt.add(rs.getInt(1));
//				lt.add(rs.getString(2));
//				lt.add(rs.getString(3));
//				lt.add(rs.getInt(4));
//				lt.add(rs.getString(5));
//				lt.add(rs.getString(6));
//				lt.add(rs.getString(7));
				lt.add(rs.getString(1));
				lt.add(rs.getString(2));
			
			}
			
		}catch(Exception tt) {
			System.out.println(tt);
		}
		return lt;
	}
}
