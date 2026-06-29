<%@ page import="com.vikram.model.JobApplication"%>

<%
JobApplication job = (JobApplication) request.getAttribute("job");
%>
<%
response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
response.setHeader("Pragma", "no-cache");
response.setDateHeader("Expires", 0);

if (session.getAttribute("userId") == null) {

	response.sendRedirect("login.jsp");
	return;
}
%>
<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>Edit Application</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

</head>

<body class="bg-light">

	<div class="container mt-5">

		<div class="row justify-content-center">

			<div class="col-md-8">

				<div class="card shadow">

					<div class="card-header bg-warning text-dark">

						<h3>Edit Application</h3>

					</div>

					<div class="card-body">

						<form action="UpdateApplicationServlet" method="post">

							<input type="hidden" name="appId" value="<%=job.getAppId()%>">

							<div class="mb-3">

								<label>Company Name</label> <input type="text"
									name="companyName" class="form-control"
									value="<%=job.getCompanyName()%>" required>

							</div>

							<div class="mb-3">

								<label>Job Role</label> <input type="text" name="jobRole"
									class="form-control" value="<%=job.getJobRole()%>" required>

							</div>

							<div class="mb-3">

								<label>Applied Date</label> <input type="date"
									name="appliedDate" class="form-control"
									value="<%=job.getAppliedDate()%>" required>

							</div>

							<div class="mb-3">

								<label>Status</label> <select name="status" class="form-select">

									<option value="Applied"
										<%=job.getStatus().equals("Applied") ? "selected" : ""%>>

										Applied</option>

									<option value="Interview Scheduled"
										<%=job.getStatus().equals("Interview Scheduled") ? "selected" : ""%>>

										Interview Scheduled</option>

									<option value="Selected"
										<%=job.getStatus().equals("Selected") ? "selected" : ""%>>

										Selected</option>

									<option value="Rejected"
										<%=job.getStatus().equals("Rejected") ? "selected" : ""%>>

										Rejected</option>

								</select>

							</div>

							<div class="mb-3">

								<label>Interview Date</label> <input type="date"
									name="interviewDate" class="form-control"
									value="<%=job.getInterviewDate() == null ? "" : job.getInterviewDate()%>">

							</div>

							<div class="mb-3">

								<label>Notes</label>

								<textarea name="notes" class="form-control" rows="4"><%=job.getNotes() == null ? "" : job.getNotes()%></textarea>

							</div>

							<div class="d-grid">

								<button class="btn btn-success">Update Application</button>

							</div>

						</form>

					</div>

				</div>

			</div>

		</div>

	</div>

</body>
</html>