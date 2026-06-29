<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Job Application</title>

<!-- Bootstrap 5 CDN -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

</head>

<body class="bg-light">

	<div class="container py-5">

		<div class="row justify-content-center">

			<div class="col-md-8 col-lg-6">

				<div class="card shadow">

					<div class="card-header bg-primary text-white text-center">
						<h3>Add Job Application</h3>
					</div>

					<div class="card-body">

						<form action="ApplicationServlet" method="post">

							<div class="mb-3">
								<label class="form-label">Company Name</label> <input
									type="text" name="companyName" class="form-control"
									placeholder="Enter company name" required>
							</div>

							<div class="mb-3">
								<label class="form-label">Job Role</label> <input type="text"
									name="jobRole" class="form-control"
									placeholder="Enter job role" required>
							</div>

							<div class="mb-3">
								<label class="form-label">Applied Date</label> <input
									type="date" name="appliedDate" class="form-control" required>
							</div>

							<div class="mb-3">
								<label class="form-label">Status</label> <select name="status"
									class="form-select" required>

									<option value="">Select Status</option>
									<option value="Applied">Applied</option>
									<option value="Interview Scheduled">Interview
										Scheduled</option>
									<option value="Selected">Selected</option>
									<option value="Rejected">Rejected</option>

								</select>
							</div>

							<div class="mb-3">
								<label class="form-label"> Interview Date </label> <input
									type="date" name="interviewDate" class="form-control">
							</div>

							<div class="mb-3">
								<label class="form-label">Notes</label>

								<textarea name="notes" class="form-control" rows="4"
									placeholder="Additional notes...">
                            </textarea>
							</div>

							<div class="d-grid">
								<button type="submit" class="btn btn-primary">Save
									Application</button>
							</div>

						</form>

					</div>

				</div>

			</div>

		</div>

	</div>

</body>
</html>