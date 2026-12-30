
package com.campus.servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.sql.*;

@WebServlet("/viewItems")
public class ViewItemsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head><title>All Items</title></head>");
        out.println("<body>");

        out.println("<h2>All Reported Items</h2>");

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM items ORDER BY item_id DESC";

            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            out.println("<table border='1' cellpadding='10'>");

            out.println("<tr>");
            out.println("<th>Item ID</th>");
            out.println("<th>Item Name</th>");
            out.println("<th>Description</th>");
            out.println("<th>Category</th>");
            out.println("<th>Status</th>");
            out.println("<th>Location</th>");
            out.println("<th>Date</th>");
            out.println("</tr>");

            while (rs.next()) {

                out.println("<tr>");

                out.println("<td>" + rs.getInt("item_id") + "</td>");
                out.println("<td>" + rs.getString("item_name") + "</td>");
                out.println("<td>" + rs.getString("description") + "</td>");
                out.println("<td>" + rs.getString("category") + "</td>");
                out.println("<td>" + rs.getString("item_status") + "</td>");
                out.println("<td>" + rs.getString("location") + "</td>");
                out.println("<td>" + rs.getDate("date_reported") + "</td>");

                out.println("</tr>");
            }

            out.println("</table>");

            con.close();

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }

        out.println("</body></html>");
    }
}