<%@ page contentType="text/html;charset=UTF-8" language="java" %>
 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Client Home</title>
 
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">
 
</head>
<body>
 
<div class="container mt-5">
 
    <div class="card shadow">
 
        <div class="card-header bg-success text-white">
 
            <h2 class="text-center">
                Welcome Client
            </h2>
 
        </div>
 
        <div class="card-body">
 
            <h4>Hello, ${sessionScope.email}</h4>
 
            <hr>
 
            <p>
                You have successfully logged in using OTP verification.
            </p>
 
            <p>
                Use the menu above to:
            </p>
 
            <ul>
                <li>View Your Details</li>
                <li>Update Mobile Number</li>
                <li>Logout</li>
            </ul>
 
        </div>
 
    </div>
 
</div>
 
</body>
</html>
 