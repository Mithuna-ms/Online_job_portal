<%@ include file="../includes/header.jsp" %>
<div class="container">
    <h2>Apply for Job</h2>
    <form action="${pageContext.request.contextPath}/apply" method="post">
        <input type="hidden" name="jobId" value="${param.jobId}">
        
        <label>Full Name:</label><br>
        <input type="text" name="fullName" required><br><br>
        
        <label>Resume (Text):</label><br>
        <textarea name="resume" rows="5" required></textarea><br><br>
        
        <button type="submit">Submit Application</button>
    </form>
</div>
<%@ include file="../includes/footer.jsp" %>
