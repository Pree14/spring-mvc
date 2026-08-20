<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
 
<!DOCTYPE html>
 
<html>
 
<head>
 
<meta charset="UTF-8">
 
<title>
<tiles:getAsString name="title"/>
</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
 
</head>
 
<body>
 <div class="container">
<!-- Header -->
 
<tiles:insertAttribute name="header"/>
 
<hr>
 
<!-- Menu -->
 
<tiles:insertAttribute name="menu"/>
 
<hr>
 
<!-- Body -->
 
<tiles:insertAttribute name="body"/>
 
<hr>
 
<!-- Footer -->
 
<tiles:insertAttribute name="footer"/>
 </div>
</body>
 
</html>
 