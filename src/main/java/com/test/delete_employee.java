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

/**
 * Servlet implementation class delete_employee
 */
@WebServlet("/delete_employee")
public class delete_employee extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public delete_employee() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int id=Integer.parseInt(request.getParameter("empid"));
		String query="delete from employee where empid=?";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection( "jdbc:mysql://localhost:3306/employee", "root", "123456" );
			PreparedStatement statement=connection.prepareStatement(query);
			statement.setInt(1, id);
			int res= statement.executeUpdate();
			System.out.println(res+ "  row delete...........");
			
			//----------------------------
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
			    				    "<h2 style='color:white;'>Delete successfully! 🥲🥲</h2>" +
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
			    				    "<h2 style='color:white;'>delete Failed! 🥲🥲</h2>" +
			    				    "<br>" +
			    				    "<a href='index.html'>" +
			    				    "<button style='padding:10px 20px; font-size:16px;'>Go Back</button>" +
			    				    "</a>" +
			    				    "</div>" +

			    				    "</body>" +
			    				    "</html>"
			    );
			}
			//--------------------------------
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
