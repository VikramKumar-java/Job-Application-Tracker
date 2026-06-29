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
<title>Home Page</title>

<!-- Bootstrap CSS -->

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<!-- Bootstrap Icons -->

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

<style>
body {
	background-color: #f8f9fa;
}

.card {
	transition: 0.3s;
}

.card:hover {
	transform: translateY(-5px);
}

.welcome-box {
	background: white;
	padding: 30px;
	border-radius: 10px;
	box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
}
</style>

</head>
<body>

	<div class="container mt-5">


		<div class="welcome-box text-center mb-4">
			<h2>Welcome to Job Application Tracker</h2>
			<p class="text-muted">Manage your job applications easily</p>
		</div>

		<div class="row g-4">

			<!-- Add Application -->
			<div class="col-md-4">
				<div class="card text-center shadow">
					<div class="card-body">
						<i class="bi bi-plus-circle-fill display-4 text-success"></i>
						<h4 class="mt-3">Add Application</h4>
						<p>Add a new job application.</p>

						<a href="addApplication.jsp" class="btn btn-success"> Add </a>
					</div>
				</div>
			</div>

			<!-- View Applications -->
			<div class="col-md-4">
				<div class="card text-center shadow">
					<div class="card-body">
						<i class="bi bi-card-list display-4 text-primary"></i>
						<h4 class="mt-3">View Applications</h4>
						<p>View all submitted applications.</p>

						<a href="ViewApplicationsServlet" class="btn btn-primary">
							View </a>
					</div>
				</div>
			</div>

			<!-- Logout -->
			<div class="col-md-4">
				<div class="card text-center shadow">
					<div class="card-body">
						<i class="bi bi-box-arrow-right display-4 text-danger"></i>
						<h4 class="mt-3">Logout</h4>
						<p>Securely logout from account.</p>

						<a href="LogoutServlet" class="btn btn-danger"> Logout </a>
					</div>
				</div>
			</div>

		</div>


	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>