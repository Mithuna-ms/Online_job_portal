<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    // Check if user is logged in (redundant with servlet but safe)
    if (session == null || session.getAttribute("user") == null) {
        response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Job Listings - JobPortal</title>
    <link href="https://cdn.jsdelivr.net/npm/tailwindcss@2.2.19/dist/tailwind.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
        }
        /* Fallback for line-clamp if Tailwind doesn't handle it */
        .line-clamp-3 {
            display: -webkit-box;
            -webkit-line-clamp: 3;
            -webkit-box-orient: vertical;
            overflow: hidden;
        }
    </style>
</head>
<body class="min-h-screen flex flex-col">

<jsp:include page="../includes/header.jsp" />  <!-- Assumes WebContent/includes/header.jsp exists -->

<main class="flex-1 py-10 px-6">
    <div class="max-w-7xl mx-auto">
        <div class="text-center mb-10 text-white">
            <h1 class="text-4xl font-bold mb-2">Find Your Dream Job</h1>
            <p class="text-lg opacity-90">Browse through our latest opportunities</p>

            <!-- Flash Messages: Check both params (from redirects) and attributes (from forwards) -->
            <c:choose>
                <c:when test="${not empty param.message or not empty message}">
                    <div class="bg-green-500 text-white p-3 rounded my-4">
                        <c:choose>
                            <c:when test="${not empty param.message and param.message == 'applied'}">✅ Successfully applied to the job!</c:when>
                            <c:when test="${not empty message and message == 'applied'}">✅ Successfully applied to the job!</c:when>
                            <c:otherwise>
                                <c:out value="${param.message != null ? param.message : message}" default="Success!"/>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </c:when>
            </c:choose>
            
            <c:choose>
                <c:when test="${not empty param.error or not empty error}">
                    <div class="bg-red-500 text-white p-3 rounded my-4">
                        <c:choose>
                            <c:when test="${not empty param.error and param.error == 'already_applied'}">⚠️ You have already applied to this job.</c:when>
                            <c:when test="${not empty error and error == 'already_applied'}">⚠️ You have already applied to this job.</c:when>
                            <c:when test="${not empty param.error and param.error == 'application_failed'}">❌ Failed to apply. Please try again.</c:when>
                            <c:when test="${not empty error and error == 'application_failed'}">❌ Failed to apply. Please try again.</c:when>
                            <c:when test="${not empty param.error and param.error == 'invalid_job_id'}">❌ Invalid job ID.</c:when>
                            <c:when test="${not empty error and error == 'invalid_job_id'}">❌ Invalid job ID.</c:when>
                            <c:when test="${not empty param.error and param.error == 'server_error'}">❌ Server error. Please try again later.</c:when>
                            <c:when test="${not empty error and error == 'server_error'}">❌ Server error. Please try again later.</c:when>
                            <c:otherwise>
                                <c:out value="${param.error != null ? param.error : error}" default="An error occurred."/>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </c:when>
            </c:choose>
        </div>

        <!-- Job Cards -->
        <c:choose>
            <c:when test="${not empty jobs}">
                <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
                    <c:forEach var="job" items="${jobs}">
                        <div class="bg-white rounded-xl p-6 shadow-lg hover:shadow-2xl transition-shadow duration-300">
                            <div class="mb-4">
                                <h3 class="text-xl font-semibold text-gray-900 mb-1">
                                    <c:out value="${job.title}" default="Untitled Job"/>
                                </h3>
                                <p class="text-blue-600 font-medium">
                                    <c:out value="${job.company}" default="Unknown Company"/>
                                </p>
                                <p class="text-sm text-gray-500">
                                    Posted by: <c:out value="${job.posterName}" default="Anonymous"/>
                                </p>
                            </div>

                            <p class="text-gray-700 text-sm mb-4 line-clamp-3">
                                <c:out value="${job.description}" default="No description available"/>
                            </p>

                            <div class="mb-6 text-gray-600 text-sm">
                                <div class="flex items-center mb-2">
                                    <i class="fas fa-map-marker-alt mr-2"></i>
                                    <span><c:out value="${job.location}" default="Not specified"/></span>
                                </div>
                                <div class="flex items-center">
                                    <i class="fas fa-dollar-sign mr-2"></i>
                                    <span><c:out value="${job.salary}" default="Negotiable"/></span>
                                </div>
                            </div>

                            <!-- Apply Button -->
                            <c:choose>
                                <c:when test="${job.applied}">
                                    <button disabled class="w-full bg-gray-400 text-white py-2 px-4 rounded-lg cursor-not-allowed">
                                        ✅ Already Applied
                                    </button>
                                </c:when>
                                <c:otherwise>
                                    <form action="${pageContext.request.contextPath}/apply-job" method="post">
                                        <input type="hidden" name="jobId" value="${job.id}" />
                                        <input type="hidden" name="coverLetter" value="I am interested in this position and would like to apply." />
                                        <button type="submit" class="w-full bg-blue-600 text-white py-2 px-4 rounded-lg hover:bg-blue-700 transition-colors">
                                            <i class="fas fa-paper-plane mr-2"></i>Apply Now
                                        </button>
                                    </form>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </c:forEach>
                </div>
            </c:when>
            <c:otherwise>
                <div class="text-center py-12 bg-white rounded-xl">
                    <i class="fas fa-search text-gray-400 text-6xl mb-4"></i>
                    <h3 class="text-2xl font-semibold text-gray-900 mb-2">No jobs available</h3>
                    <p class="text-gray-600">Check back later for new opportunities or <a href="${pageContext.request.contextPath}/post-job" class="text-blue-600 underline">post a job</a>.</p>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</main>

<jsp:include page="../includes/footer.jsp" />  <!-- Assumes WebContent/includes/footer.jsp exists -->
</body>
</html>
