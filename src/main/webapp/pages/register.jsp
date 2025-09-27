<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Register - JobPortal</title>
    <link href="https://cdn.jsdelivr.net/npm/tailwindcss@2.2.19/dist/tailwind.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        .register-card {
            background: rgba(255, 255, 255, 0.95);
            border-radius: 1rem;
            box-shadow: 0 20px 25px rgba(0,0,0,0.1);
        }
    </style>
</head>
<body>
    <div class="register-card p-8 w-full max-w-md mx-4">
        <div class="text-center mb-8">
            <div class="w-16 h-16 bg-gradient-to-r from-green-500 to-blue-600 rounded-full flex items-center justify-center mx-auto mb-4">
                <i class="fas fa-user-plus text-white text-2xl"></i>
            </div>
            <h1 class="text-3xl font-bold text-gray-900 mb-2">Create Account</h1>
            <p class="text-gray-600">Join our job portal community</p>
        </div>

        <!-- Success Message -->
        <c:if test="${param.success == 'true'}">
            <div class="bg-green-100 border border-green-400 text-green-700 px-4 py-3 rounded mb-4">
                Registration successful! Redirecting to login...
                <script>
                    setTimeout(() => {
                        window.location.href = 'login.jsp?registered=true';
                    }, 2000);
                </script>
            </div>
        </c:if>

        <!-- Error Message -->
        <c:if test="${not empty param.error}">
            <div class="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4">
                <c:choose>
                    <c:when test="${param.error == 'email_exists'}">This email is already registered.</c:when>
                    <c:when test="${param.error == 'database'}">Database error. Try again later.</c:when>
                    <c:when test="${param.error == 'validation'}">Please fill out all fields correctly.</c:when>
                    <c:when test="${param.error == 'password_mismatch'}">Passwords do not match.</c:when>
                    <c:otherwise>Registration failed. Please try again.</c:otherwise>
                </c:choose>
            </div>
        </c:if>

        <!-- Registration Form -->
        <form action="${pageContext.request.contextPath}/register" method="post" class="space-y-6">
            <div>
                <label class="block text-sm font-medium mb-1">Full Name</label>
                <input type="text" name="name" required class="w-full p-2 border rounded" placeholder="Your name">
            </div>
            <div>
                <label class="block text-sm font-medium mb-1">Email</label>
                <input type="email" name="email" required class="w-full p-2 border rounded" placeholder="you@example.com">
            </div>
            <div>
                <label class="block text-sm font-medium mb-1">Password</label>
                <input type="password" name="password" required class="w-full p-2 border rounded" placeholder="Password">
            </div>
            <div>
                <label class="block text-sm font-medium mb-1">Confirm Password</label>
                <input type="password" name="confirmPassword" required class="w-full p-2 border rounded" placeholder="Confirm Password">
            </div>
            <button type="submit" class="w-full bg-gradient-to-r from-green-600 to-blue-600 text-white py-2 rounded">
                Create Account
            </button>
        </form>

        <div class="mt-6 text-center text-sm">
            Already have an account?
            <a href="login.jsp" class="text-blue-600 hover:underline">Sign in</a>
        </div>
    </div>
</body>
</html>
