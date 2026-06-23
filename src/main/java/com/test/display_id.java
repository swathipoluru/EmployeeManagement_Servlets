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
 * Servlet implementation class display_id
 */
@WebServlet("/display_id")
public class display_id extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public display_id() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		

		response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int id = Integer.parseInt(request.getParameter("empid")); 
        String query = "SELECT * FROM employee WHERE empid = ?";
       

        try {
          

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection( "jdbc:mysql://localhost:3306/employee", "root", "123456" );

            
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            out.println("<table  border='1' style='border-collapse: collapse; width: 100%; text-align: center;'>\r\n"
					+"        <thead>\r\n"
					+"             <tr>\r\n"
					+"                 <th>id</th>\r\n"
					+"                  <th>Name</th>\r\n"
					+"                   <th>age</th>\r\n"
					
					+"                     <th>salary</th>\r\n"
					+"                      <th>company</th>\r\n"
					+"                       <th>location</th>\r\n"
					
					+"                        </tr>\r\n"
					+"                   </thead>"
					);

            if(rs.next()) {
               
                out.println("<tr>");
                out.println("<td>"+rs.getInt(1)+"</td>");
                out.println("<td>"+rs.getString(2)+"</td>");
                out.println("<td>"+rs.getInt(3)+"</td>");
//                out.println("<td>"+rs.getString(4)+"</td>");
                out.println("<td>"+rs.getString(4)+"</td>");
                out.println("<td>"+rs.getString(5)+"</td>");
                out.println("<td>"+rs.getString(6)+"</td>");
                
                out.println("</tr></table>");
            } else {
                out.println("<p style='color:red;'>No student found with ID: "+id+"</p>");
            }

            con.close();
        
        } catch(Exception e) {
            out.println("<p style='color:red;'>Error: "+e.getMessage()+"</p>");
        }

	}

}
