<%
response.setHeader("Cache-Control","no-cache, no-store, must-revalidate");
response.setHeader("Pragma","no-cache");
response.setDateHeader("Expires",0);

if(session.getAttribute("userId")==null){

    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Application</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body>

<div class="container mt-5">

    <div class="card shadow">
        <div class="card-header">
            <h3>Add Job Application</h3>
        </div>

        <div class="card-body">

            <form action="AddApplicationServlet" method="post">

                <div class="mb-3">
                    <label>Company Name</label>
                    <input type="text" name="companyName" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label>Job Role</label>
                    <input type="text" name="jobRole" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label>Application Date</label>
                    <input type="date" name="applicationDate" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label>Status</label>
                    <select name="status" class="form-control">
                        <option>Applied</option>
                        <option>Interview Scheduled</option>
                        <option>Selected</option>
                        <option>Rejected</option>
                    </select>
                </div>

                <button type="submit" class="btn btn-success">
                    Add Application
                </button>

            </form>

        </div>
    </div>

</div>

</body>
</html>