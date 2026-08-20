<div class="container mt-5">
 
    <div class="card shadow">
 
        <div class="card-header bg-success text-white">
 
            <h3 class="text-center">
                My Profile
            </h3>
 
        </div>
 
      
 
<div class="container mt-3">
 
    <div class="row justify-content-center">
 
        <div class="col-md-6">
 
            <div class="card shadow-lg border-0">
 
                <div class="card-body text-center">
 
                    <img src="${pageContext.request.contextPath}/userImage/${user.id}"
                         width="150"
                         height="150"
                         class="rounded-circle border border-3 border-success"
                         style="object-fit:cover;">
 
                    <h3 class="mt-3 text-success">
                        ${user.name}
                    </h3>
 
                    <p class="text-muted">
                        Client Profile
                    </p>
 
                    <hr>
 
                    <div class="row mb-3">
 
                        <div class="col-4">
                            <strong>ID</strong>
                        </div>
 
                        <div class="col-8">
                            ${user.id}
                        </div>
 
                    </div>
 
                    <div class="row mb-3">
 
                        <div class="col-4">
                            <strong>Mobile</strong>
                        </div>
 
                        <div class="col-8">
                            ${user.mobile}
                        </div>
 
                    </div>
 
                    <div class="row mb-3">
 
                        <div class="col-4">
                            <strong>Email</strong>
                        </div>
 
                        <div class="col-8">
                            ${user.email}
                        </div>
 
                    </div>
 
                    <hr>
 
                    <a href="updateMobile"
                       class="btn btn-success">
                        Update Mobile
                    </a>
 
                </div>
 
            </div>
 
        </div>
 
    </div>
 
</div>
    </div>
 
</div>
 