<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="../includes/header.jsp" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Home - JobPortal</title>
    <link href="https://cdn.jsdelivr.net/npm/tailwindcss@2.2.19/dist/tailwind.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
</head>
<body class="bg-gradient-to-br from-blue-500 via-purple-500 to-pink-500 min-h-screen flex flex-col">

    <!-- Main Content -->
    <main class="flex-grow flex items-center justify-center px-4">
        <div class="bg-white bg-opacity-90 p-10 rounded-2xl shadow-lg text-center max-w-xl w-full">
            <div class="mb-6">
                <div class="w-16 h-16 mx-auto bg-gradient-to-r from-indigo-500 to-purple-600 text-white flex items-center justify-center rounded-full shadow-md mb-4">
                    <i class="fas fa-briefcase text-2xl"></i>
                </div>
                <h1 class="text-3xl font-bold text-gray-800 mb-2">Welcome to Job Real Portal</h1>
                <p class="text-gray-600 text-md">Find and apply for jobs easily with one click.</p>
            </div>

            <a href="pages/job-list.jsp" class="inline-block bg-gradient-to-r from-green-500 to-blue-500 hover:from-green-600 hover:to-blue-600 text-white font-semibold py-3 px-6 rounded-lg shadow-md transition-transform transform hover:scale-105">
                <i class="fas fa-search mr-2"></i> Browse Jobs
            </a>

            <div class="mt-6 text-sm text-gray-500">
                <p>Need help? <a href="#" class="text-blue-700 font-medium hover:underline">Contact Support</a></p>
            </div>
        </div>
    </main>

    <%@ include file="../includes/footer.jsp" %>
</body>
</html>
