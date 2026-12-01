package com.lachoo.library;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try (Connection con = DBUtil.getConnection()) {
            if ("delete".equals(action)) {
                try (PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE id=?")) {
                    ps.setInt(1, Integer.parseInt(req.getParameter("id")));
                    ps.executeUpdate();
                }
            } else {
                try (PreparedStatement ps = con.prepareStatement("INSERT INTO students(name,roll_no,email,phone) VALUES(?,?,?,?)")) {
                    ps.setString(1, req.getParameter("name"));
                    ps.setString(2, req.getParameter("roll_no"));
                    ps.setString(3, req.getParameter("email"));
                    ps.setString(4, req.getParameter("phone"));
                    ps.executeUpdate();
                }
            }
            resp.sendRedirect(req.getContextPath() + "/students.jsp");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/students.jsp").forward(req, resp);
        }
    }
}
