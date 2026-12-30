
package com.campus.servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.sql.*;

@WebServlet("/report")
public class ReportServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String itemName = request.getParameter("item_name");
        String description = request.getParameter("description");
        String category = request.getParameter("category");
        String status = request.getParameter("item_status");
        String location = request.getParameter("location");

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO items "
                    + "(item_name, description, category, item_status, location, date_reported) "
                    + "VALUES (?, ?, ?, ?, ?, CURDATE())";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, itemName);
            ps.setString(2, description);
            ps.setString(3, category);
            ps.setString(4, status);
            ps.setString(5, location);

            int result = ps.executeUpdate();

            if (result > 0) {
                response.getWriter().println("Item Reported Successfully!");
            }

            con.close();

        } catch (Exception e) {
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
