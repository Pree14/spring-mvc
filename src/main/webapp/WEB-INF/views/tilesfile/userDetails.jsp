<%@ taglib prefix="c"
    uri="http://java.sun.com/jsp/jstl/core"%>
 
<h2 class="text-center text-primary mb-4">
        User Details
    </h2>
 
    <table class="table table-bordered table-hover table-striped shadow">
 
        <thead class="table-dark">
 
            <tr>
                <th>Id</th>
                <th>Profile</th>
                <th>Name</th>
                <th>Mobile</th>
                <th>Email</th>
            </tr>
 
        </thead>
 
        <tbody>
 
            <c:forEach items="${users}" var="u">
 
                <tr>
 
                    <td>${u.id}</td>
 
                    <td>
                        <img src="${pageContext.request.contextPath}/userImage/${u.id}"
                             width="80"
                             height="80"
                             style="border-radius:50%;
                                    object-fit:cover;
                                    border:2px solid #333;">
                    </td>
 
                    <td>${u.name}</td>
 
                    <td>${u.mobile}</td>
 
                    <td>${u.email}</td>
 
                </tr>
 
            </c:forEach>
 
        </tbody>
 
    </table>

 