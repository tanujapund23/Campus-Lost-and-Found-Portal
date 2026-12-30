
package com.campus.servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.sql.*;

@WebServlet("/deleteItem")
public class DeleteItemServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        int itemId = Integer.parseInt(request.getParameter("item_id"));

        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM items WHERE item_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, itemId);

            int result = ps.executeUpdate();

            if (result > 0) {
                response.getWriter().println("Item Deleted Successfully!");
            } else {
                response.getWriter().println("Item ID Not Found!");
            }

            con.close();

        } catch (Exception e) {
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}