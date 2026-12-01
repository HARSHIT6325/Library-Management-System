package com.lachoo.library;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/return")
public class ReturnServlet extends HttpServlet {
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try (Connection con = DBUtil.getConnection()) {
            con.setAutoCommit(false);
            try {
                int issueId = Integer.parseInt(req.getParameter("issue_id"));
                int bookId;
                try (PreparedStatement find = con.prepareStatement("SELECT book_id,status FROM issue_records WHERE id=? FOR UPDATE")) {
                    find.setInt(1, issueId);
                    try (ResultSet rs = find.executeQuery()) {
                        if (!rs.next() || !"ISSUED".equals(rs.getString("status"))) throw new SQLException("Record not found or book already returned.");
                        bookId = rs.getInt("book_id");
                    }
                }
                try (PreparedStatement upd = con.prepareStatement("UPDATE issue_records SET return_date=CURDATE(),status='RETURNED' WHERE id=?")) {
                    upd.setInt(1, issueId); upd.executeUpdate();
                }
                try (PreparedStatement stock = con.prepareStatement("UPDATE books SET available=available+1 WHERE id=?")) {
                    stock.setInt(1, bookId); stock.executeUpdate();
                }
                con.commit();
            } catch (Exception e) { con.rollback(); throw e; }
            resp.sendRedirect(req.getContextPath() + "/issues.jsp");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/issues.jsp").forward(req, resp);
        }
    }
}
