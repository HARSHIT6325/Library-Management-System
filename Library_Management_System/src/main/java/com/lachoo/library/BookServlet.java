package com.lachoo.library;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/books")
public class BookServlet extends HttpServlet {
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try (Connection con = DBUtil.getConnection()) {
            if ("delete".equals(action)) {
                try (PreparedStatement ps = con.prepareStatement("DELETE FROM books WHERE id=?")) {
                    ps.setInt(1, Integer.parseInt(req.getParameter("id")));
                    ps.executeUpdate();
                }
            } else if ("save".equals(action)) {
                String id = req.getParameter("id");
                String sql = (id == null || id.trim().isEmpty())
                    ? "INSERT INTO books(title,author,category,isbn,quantity,available) VALUES(?,?,?,?,?,?)"
                    : "UPDATE books SET title=?,author=?,category=?,isbn=?,quantity=?,available=available+(?-?) WHERE id=?";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, req.getParameter("title"));
                    ps.setString(2, req.getParameter("author"));
                    ps.setString(3, req.getParameter("category"));
                    ps.setString(4, req.getParameter("isbn"));
                    int qty = Integer.parseInt(req.getParameter("quantity"));
                    if (qty < 1) throw new IllegalArgumentException("Quantity must be at least 1.");
                    ps.setInt(5, qty);
                    if (id == null || id.trim().isEmpty()) ps.setInt(6, qty);
                    else {
                        // Keep already-issued copies accounted for: available = old available + new total - old total.
                        ps.setInt(6, qty);
                        try (PreparedStatement old = con.prepareStatement("SELECT quantity FROM books WHERE id=?")) {
                            old.setInt(1, Integer.parseInt(id));
                            try (java.sql.ResultSet rs = old.executeQuery()) {
                                if (!rs.next()) throw new IllegalArgumentException("Book record not found.");
                                ps.setInt(7, rs.getInt(1));
                            }
                        }
                        ps.setInt(8, Integer.parseInt(id));
                    }
                    ps.executeUpdate();
                }
            }
            resp.sendRedirect(req.getContextPath() + "/books.jsp");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/books.jsp").forward(req, resp);
        }
    }
}
