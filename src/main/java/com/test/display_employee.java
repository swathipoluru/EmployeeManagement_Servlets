package com.test;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Servlet implementation class display_employee
 */
@WebServlet("/display_employee")
public class display_employee extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public display_employee() {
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
//		doGet(request, response);.

		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
				
				
//				String query="select * from student";
				
				try {
					
					String query="select * from employee";
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee","root","123456");
					
					PreparedStatement preparedstatement=connection.prepareStatement(query);
					
	
					ResultSet row=preparedstatement.executeQuery();
					
					out.println("<table  border='1' style='border-collapse: collapse; width: 100%; text-align: center;'>\r\n"
							+"        <thead>\r\n"
							+"             <tr>\r\n"
							+"                 <th>empid</th>\r\n"
							+"                  <th>Name</th>\r\n"
							+"                   <th>age</th>\r\n"
							
							+"                     <th>salary</th>\r\n"
							+"                      <th>company</th>\r\n"
							+"                       <th>locatiom</th>\r\n"
						
							+"                        </tr>\r\n"
							+"                   </thead>"
							);
					while(row.next()) {
						out.println("<tr>");
						out.println("<td>"+row.getInt(1)+"</td>");
						out.println("<td>"+row.getString(2)+"</td>");
						out.println("<td>"+row.getInt(3)+"</td>");
//						out.println("<td>"+row.getString(4)+"</td>");
					     out.println("<td>"+row.getString(4)+"</td>");
					     out.println("<td>"+row.getString(5)+"</td>");
						out.println("<td>"+row.getString(6)+"</td>");
					     
					}
					out.println("</table>");
					
				}
				catch(Exception e){

					e.printStackTrace();
				}
		
	}

}
