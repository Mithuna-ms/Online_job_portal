<%@ include file="includes/header.jsp" %>
<h2>Welcome to Job Portal</h2>
<p>Find your dream job or post a job opening for talented people.</p>
<div class="actions">
    <a href="<%=request.getContextPath()%>/pages/job-list.jsp" class="btn">Browse Jobs</a>
    <a href="<%=request.getContextPath()%>/pages/register.jsp" class="btn btn-secondary">Sign Up</a>
</div>
<%@ include file="includes/footer.jsp" %>

