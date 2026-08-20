<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div style="height:auto;  background-color: #e2aded;color:black;text-align:center;padding:35px;">
 
<h2 style="text-aligh:center;">
    Admin Login
</h2>
<div>
<form action="adminCheck" method="post">
 
    Username:
    <input type="text" name="username"/>
 
    <br><br>
 
    Password:
    <input type="password" name="password"/>
 
    <br><br>
 
    <input type="submit" value="Login"/>
 
</form>
 
${msg}
 
 
</div>
</div>
 