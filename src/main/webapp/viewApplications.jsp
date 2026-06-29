<%@ page import="java.util.ArrayList"%>
<%@ page import="com.vikram.model.JobApplication"%>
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
<title>My Applications</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

<style>
body {
	background: #f5f7fa;
}

.card {
	border: none;
	border-radius: 15px;
}

.table th {
	text-align: center;
}

.table td {
	vertical-align: middle;
	text-align: center;
}
</style>

</head>
<body>

	<div class="container mt-5">

		<div class="card shadow-lg">

			<div class="card-header bg-primary text-white">

				<div class="d-flex justify-content-between align-items-center">

					<h3>
						<i class="bi bi-card-list"></i> My Applications
					</h3>

					<a href="home.jsp" class="btn btn-light"> <i
						class="bi bi-house-fill"></i> Home
					</a>

				</div>

			</div>

			<div class="card-body">

				<table class="table table-hover table-bordered">

					<thead class="table-dark">

						<tr>

							<th>ID</th>
							<th>Company</th>
							<th>Role</th>
							<th>Applied Date</th>
							<th>Status</th>
							<th>Action</th>

						</tr>

					</thead>

					<tbody>

						<%

                ArrayList<JobApplication> list =
                (ArrayList<JobApplication>)request.getAttribute("applications");

                if(list!=null && list.size()>0){

                    for(JobApplication job:list){

                %>

						<tr>

							<td><%=job.getAppId()%></td>

							<td><%=job.getCompanyName()%></td>

							<td><%=job.getJobRole()%></td>

							<td><%=job.getAppliedDate()%></td>

							<td>
								<%

                    if(job.getStatus().equals("Applied")){

                    %> <span class="badge bg-primary"> Applied </span> <%

                    }else if(job.getStatus().equals("Interview Scheduled")){

                    %> <span class="badge bg-warning text-dark">
									Interview Scheduled </span> <%

                    }else if(job.getStatus().equals("Selected")){

                    %> <span class="badge bg-success"> Selected </span>

								<%

                    }else{

                    %> <span class="badge bg-danger"> Rejected </span> <%

                    }

                    %>

							</td>

							<td><a
								href="EditApplicationServlet?appId=<%=job.getAppId()%>"
								class="btn btn-warning btn-sm"> Update </a> <a
								href="DeleteApplicationServlet?appId=<%=job.getAppId()%>"
								class="btn btn-danger btn-sm"
								onclick="return confirm('Are you sure you want to delete this application?')">

									<i class="bi bi-trash-fill"></i> Delete

							</a></td>

						</tr>

						<%

                    }

                }else{

                %>

						<tr>

							<td colspan="6">

								<div class="alert alert-info mb-0">No Applications Found</div>

							</td>

						</tr>

						<%

                }

                %>

					</tbody>

				</table>

			</div>

		</div>

	</div>

</body>
</html>