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

@WebServlet("/issue")
public class IssueServlet extends HttpServlet {
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try (Connection con = DBUtil.getConnection()) {
            con.setAutoCommit(false);
            try {
                int bookId = Integer.parseInt(req.getParameter("book_id"));
                int studentId = Integer.parseInt(req.getParameter("student_id"));
                try (PreparedStatement check = con.prepareStatement("SELECT available FROM books WHERE id=? FOR UPDATE")) {
                    check.setInt(1, bookId);
                    try (ResultSet rs = check.executeQuery()) {
                        if (!rs.next() || rs.getInt("available") < 1) throw new SQLException("This book is not currently available.");
                    }
                }
                try (PreparedStatement student = con.prepareStatement("SELECT id FROM students WHERE id=?")) {
                    student.setInt(1, studentId);
                    try (ResultSet rs = student.executeQuery()) { if (!rs.next()) throw new SQLException("Student record not found."); }
                }
                try (PreparedStatement ins = con.prepareStatement("INSERT INTO issue_records(book_id,student_id,issue_date,due_date,status) VALUES(?,?,CURDATE(),DATE_ADD(CURDATE(), INTERVAL 14 DAY),'ISSUED')")) {
                    ins.setInt(1, bookId); ins.setInt(2, studentId); ins.executeUpdate();
                }
                try (PreparedStatement upd = con.prepareStatement("UPDATE books SET available=available-1 WHERE id=?")) {
                    upd.setInt(1, bookId); upd.executeUpdate();
                }
                con.commit();
            } catch (Exception e) { con.rollback(); throw e; }
            resp.sendRedirect(req.getContextPath() + "/issues.jsp");
        } catch (Exception e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/issueBook.jsp").forward(req, resp);
        }
    }
}
