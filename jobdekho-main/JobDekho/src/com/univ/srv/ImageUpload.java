package com.univ.srv;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

/**
 * Servlet implementation class ImageUpload
 */
@WebServlet("/ImageUpload")
@MultipartConfig(maxFileSize = 16177215)
public class ImageUpload extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ImageUpload() {
        super();
        // TODO Auto-generated constructor stub
    }

    public int uploadFile
    (String firstName,String lastName,InputStream file)
   {
       int row = 0;
       try{
String SQL= "INSERT INTO user(firstname, lastname,image) values (?, ?, ?)";
   Class.forName("com.mysql.cj.jdbc.Driver");    
 Connection connection
           = DriverManager.getConnection
       ("jdbc:mysql://localhost:3306/student" ,"root","");
 PreparedStatement ps;
       try {
 ps= connection.prepareStatement(SQL);
 ps.setString(1, firstName);
 ps.setString(2, lastName);
 if (file != null) {
 // Fetches the input stream of the upload file 
 // for the blob column
    ps.setBlob(3, file);
           }
 // Sends the statement to the database server
    row = ps.executeUpdate();
       }
       catch (SQLException e) {
           System.out.println(e.getMessage());
       }
   }catch(Exception t)
       {}
       return row;
   }
    
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 // Getting the parametes from web page
		   String firstName= request.getParameter("firstName");
		   String lastName= request.getParameter("lastName");
		  
		        // Input stream of the upload file
		   InputStream in= null;
		   String message = null;
		  
		        // Obtains the upload file
		        // part in this multipart request
		  Part filePart=request.getPart("photo");
		  
		        if (filePart != null) {
		  
		   // Print some information for debugging
		 System.out.println(filePart.getName());
		 System.out.println(filePart.getSize());
		 System.out.println(filePart.getContentType());
		 // Obtains input stream of the upload file
		    in= filePart.getInputStream();
		        }
		        
		 //Sends the statement to the database server
		int row= uploadFile(firstName,lastName,in);
		        if (row > 0) {
		 message = "File uploaded and "
		                  + "saved into database";
		        }
		        System.out.println(message);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
