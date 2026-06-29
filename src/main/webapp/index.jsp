<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Job Tracker - Registration</title>

<!-- Bootstrap 5 CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<style>

    body{
        background-color:#f8f9fa;
    }

    .register-card{
        border-radius:15px;
        box-shadow:0 4px 20px rgba(0,0,0,0.1);
    }
</style>

</head>
<body>

<div class="container">

    <div class="row justify-content-center align-items-center min-vh-100">

        <div class="col-lg-5 col-md-7 col-sm-10">

            <div class="card register-card">

                <div class="card-body p-4">

                    <h2 class="text-center mb-4">
                        Job Application Tracker
                    </h2>

                    <h5 class="text-center text-muted mb-4">
                        Create Your Account
                    </h5>

                    <form action="RegisterServlet" method="post">

                        <div class="mb-3">
                            <label class="form-label">
                                FirstName
                            </label>

                            <input type="text"
                                   name="fullname"
                                   class="form-control"
                                   placeholder="Enter your full name"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">
                                Email Address
                            </label>

                            <input type="email"
                                   name="email"
                                   class="form-control"
                                   placeholder="Enter your email"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">
                                Mobile Number
                            </label>

                            <input type="text"
                                   name="mobile"
                                   class="form-control"
                                   placeholder="Enter mobile number"
                                   pattern="[0-9]{10}"
                                   maxlength="10"
                                   required>
                        </div>

                        <div class="mb-4">
                            <label class="form-label">
                                Password
                            </label>

                            <input type="password"
                                   name="password"
                                   class="form-control"
                                   placeholder="Enter password"
                                   required>
                        </div>

                        <div class="d-grid">
                            <button type="submit"
                                    class="btn btn-primary">
                                Register
                            </button>
                        </div>

                    </form>

                    <div class="text-center mt-4">

                        Already have an account?

                        <a href="login.jsp"
                           class="text-decoration-none">
                            Login Here
                        </a>

                    </div>

                </div>

            </div>

        </div>

    </div>

</div>

<!-- Bootstrap 5 JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>

