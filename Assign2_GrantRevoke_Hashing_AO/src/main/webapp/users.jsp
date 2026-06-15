<%@page import="java.util.*"%>
<%@page import="com.va.week6.dao.UserDao"%>
<%@page import="com.va.week6.model.UserModel"%>


<html>
<body>

<h2>User Records</h2>

<table border="1">

<tr>
<th>ID</th>
<th>UserName</th>
<th>Password</th>
<th>Mobile</th>
<th>Email</th>
</tr>

<%
UserDao dao =
        new UserDao();

List<UserModel> list =
        dao.getAllUsers();

for(UserModel u : list){

%>

<tr>

<td><%=u.getId()%></td>
<td><%=u.getUsername()%></td>
<td><%=u.getPassword()%></td>
<td><%=u.getMobile()%></td>
<td><%=u.getEmail()%></td>

</tr>

<%
}
%>

</table>

</body>
</html>