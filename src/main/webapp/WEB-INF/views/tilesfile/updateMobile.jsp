<script>
 
var errorMsg = '${errorMsg}';
 
if(errorMsg != ''){
    alert(errorMsg);
}
 
</script>
 
<script>
 
var successMsg = '${successMsg}';
 
if(successMsg != ''){
    alert(successMsg);
}
 
</script>
 
 
<div class="container mt-5">
 
    <div class="card shadow">
 
        <div class="card-header bg-primary text-white">
 
            <h3 class="text-center">
                Update Mobile Number
            </h3>
 
        </div>
 
        <div class="card-body">
<div style="height:auto;  color:black;text-align:center;padding:35px;">
            <form action="updateNewMobile" method="post">
 
                <div class="mb-3">
 
                    <label class="form-label">
                        New Mobile Number
                    </label>
 
                    <input type="text"
                           name="mobile"
                       
                           required>
 
                </div>
 
                <button type="submit"
                        class="btn btn-success">
                    Update
                </button>
 
            </form>
</div>
            <br>
 
            <span class="text-success">
                ${msg}
            </span>
 
        </div>
 
    </div>
 
</div>
 