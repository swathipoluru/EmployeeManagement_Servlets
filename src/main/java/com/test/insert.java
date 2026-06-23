package com.test;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Servlet implementation class insert
 */
@WebServlet("/insert")
public class insert extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public insert() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
//	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
//	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		doGet(request, response);
	int empid=Integer.parseInt(request.getParameter("empid"));
	String empname=request.getParameter("empname");
	int empage=Integer.parseInt(request.getParameter("age"));
	String empsalary=request.getParameter("salary");
	String empcompany=request.getParameter("company");
	String emplocation=request.getParameter("location");
	
	String query = "insert into employee values(?,?,?,?,?,?)";
	try {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee","root","123456");
	
	PreparedStatement statement=connection.prepareStatement(query);
	statement.setInt(1, empid);
	statement.setString(2, empname);
	statement.setInt(3, empage);
	statement.setString(4, empsalary);
	statement.setString(5, empcompany);
	statement.setString(6, emplocation);
	int res=statement.executeUpdate();
	
	
	//-----------------------------------
	
	
	response.setContentType("text/html");

	if(res > 0) {
	    response.getWriter().println(
	    		
	    		 "<html>" +
	    				    "<body style=\"background-image:url('https://images.unsplash.com/photo-1454165804606-c3d57bc86b40');" +
	    				    "background-size:cover;" +
	    				    "background-position:center;" +
	    				    "display:flex;" +
	    				    "justify-content:center;" +
	    				    "align-items:center;" +
	    				    "height:100vh;" +
	    				    "margin:0;\">" +

	    				    "<div style='background:rgba(0,0,0,0.6); padding:30px; border-radius:10px; text-align:center;'>" +
	    				    "<h2 style='color:white;'>Inserted successfully! 🥲🥲</h2>" +
	    				    "<br>" +
	    				    "<a href='index.html'>" +
	    				    "<button style='padding:10px 20px; font-size:16px;'>Go Back</button>" +
	    				    "</a>" +
	    				    "</div>" +

	    				    "</body>" +
	    				    "</html>"
	    			);
	    
	} else {
	    response.getWriter().println(
	    		 "<html>" +
	    				    "<body style=\"background-image:url('https://images.unsplash.com/photo-1454165804606-c3d57bc86b40');" +
	    				    "background-size:cover;" +
	    				    "background-position:center;" +
	    				    "display:flex;" +
	    				    "justify-content:center;" +
	    				    "align-items:center;" +
	    				    "height:100vh;" +
	    				    "margin:0;\">" +

	    				    "<div style='background:rgba(0,0,0,0.6); padding:30px; border-radius:10px; text-align:center;'>" +
	    				    "<h2 style='color:white;'>Insertion Failed! 🥲🥲</h2>" +
	    				    "<br>" +
	    				    "<a href='index.html'>" +
	    				    "<button style='padding:10px 20px; font-size:16px;'>Go Back</button>" +
	    				    "</a>" +
	    				    "</div>" +

	    				    "</body>" +
	    				    "</html>"
	    );
	}
	System.out.println(res + "row update............");
	//------------------------------------
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	}
	}
