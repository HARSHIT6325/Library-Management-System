<%@ page import="java.sql.*,com.lachoo.library.DBUtil" %><%@ include file="header.jsp" %>
<div class="panel"><h1>Dashboard</h1><p>Welcome to the Library Management System.</p><div class="grid">
<% String[] queries={"SELECT COUNT(*) FROM books","SELECT COUNT(*) FROM students","SELECT COUNT(*) FROM issue_records WHERE status='ISSUED'","SELECT COUNT(*) FROM issue_records WHERE status='RETURNED'"}; String[] labels={"Total Book Titles","Registered Students","Books Currently Issued","Books Returned"};
try(Connection c=DBUtil.getConnection();Statement st=c.createStatement()){for(int i=0;i<queries.length;i++){try(ResultSet rs=st.executeQuery(queries[i])){rs.next();%><div class="stat"><span><%=labels[i]%></span><strong><%=rs.getInt(1)%></strong></div><%}}}catch(Exception e){%><p class="error"><%=e.getMessage()%></p><%}%>
</div></div><div class="panel"><h2>Quick Actions</h2><a class="btn" href="books.jsp">Manage Books</a> <a class="btn" href="students.jsp">Manage Students</a> <a class="btn" href="issueBook.jsp">Issue a Book</a></div>
<%@ include file="footer.jsp" %>
