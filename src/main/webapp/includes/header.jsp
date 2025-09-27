<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<nav class="bg-white shadow-lg">
    <div class="max-w-7xl mx-auto px-4">
        <div class="flex justify-between items-center h-16">
            <div class="flex items-center">
                <i class="fas fa-briefcase text-blue-600 text-2xl"></i>
                <span class="ml-2 text-xl font-bold text-gray-800">JobPortal</span>
            </div>

            <div class="flex items-center space-x-4">
                <c:choose>
                    <c:when test="${not empty sessionScope.user}">
                        <!-- Access user name -->
                        <span class="text-gray-700">
                            Welcome, ${sessionScope.user.name}
                        </span>
                        <a href="${pageContext.request.contextPath}/post-job" 
                           class="text-blue-600 hover:text-blue-800 font-semibold">
                            Post Job
                        </a>
                        <a href="${pageContext.request.contextPath}/logout" 
                           class="bg-red-500 text-white px-4 py-2 rounded-lg hover:bg-red-600 transition-colors">
                            Logout
                        </a>
                    </c:when>
                    <c:otherwise>
                        <a href="${pageContext.request.contextPath}/pages/login.jsp" 
                           class="text-blue-600 hover:text-blue-800">
                            Login
                        </a>
                        <a href="${pageContext.request.contextPath}/pages/register.jsp" 
                           class="bg-blue-500 text-white px-4 py-2 rounded-lg hover:bg-blue-600 transition-colors">
                            Register
                        </a>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</nav>
