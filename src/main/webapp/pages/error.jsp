<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Error - JobPortal</title>
    <link href="https://cdn.jsdelivr.net/npm/tailwindcss@2.2.19/dist/tailwind.min.css" rel="stylesheet">
</head>
<body class="bg-gradient-to-r from-indigo-500 to-purple-600 min-h-screen flex flex-col">

<jsp:include page="../includes/header.jsp" />

<main class="flex-grow flex items-center justify-center">
    <div class="text-center bg-white p-10 rounded-xl shadow-xl">
        <h1 class="text-4xl font-bold text-red-600 mb-4">Oops!</h1>
        <p class="text-lg text-gray-700 mb-6">Something went wrong. Please try again later.</p>
        <a href="${pageContext.request.contextPath}/pages/home.jsp"
           class="bg-blue-600 text-white px-6 py-3 rounded-lg hover:bg-blue-700 transition">
           Back to Home
        </a>
    </div>
</main>

<jsp:include page="../includes/footer.jsp" />
</body>
</html>
