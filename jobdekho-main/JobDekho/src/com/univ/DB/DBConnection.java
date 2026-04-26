package com.univ.DB;

import java.sql.DriverManager;
//import java.util.*;

import java.sql.Connection;

public class DBConnection implements DBConfig {
	 static Connection Con = null;
	public static Connection getConn() {
		try {
			Class.forName(Driver);
			Con = DriverManager.getConnection(URL,UNM,PWD);
		}catch(Exception tt) {
			System.out.println(tt);
		}
		return Con;
	}
}
