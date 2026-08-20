<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<div style="height:auto;  background-color: #e2aded;color:black;text-align:center;padding:35px;">
 
<h2 style="text-aligh:center;">
    User Register Form
</h2>
 
<!--
 
Database Name : test
 
CREATE TABLE userdata (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    mobile VARCHAR(20),
    email VARCHAR(100)
);
 
Save Image Directly in Database (BLOB)
 
ALTER TABLE userdata
ADD profile_image LONGBLOB;
 
-->
<form:form action="submit"
           method="post"
           modelAttribute="user"
           enctype="multipart/form-data">
 
    Name:
    <form:input path="name"/>
 
    <br><br>
 
    Mobile:
    <form:input path="mobile"/>
 
    <br><br>
  Email:
    <form:input path="email"/>
    
    
      <br><br>
    
    Profile Image:
    <input type="file" name="profileImage"/>
 
    <br><br>
 
    <input type="submit" value="Save"/>
 
</form:form>
 
</div>
 