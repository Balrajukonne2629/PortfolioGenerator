<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
 <link rel="stylesheet" href="<%= request.getContextPath() %>/css/resume.css">
<title>Student Resume</title>
</head>
<body>
<div class="resume">

    <!-- HEADER -->
    <div class="header">
        <h1 class="name">${sessionScope.name}</h1>
        <p class="contact">
            ${sessionScope.number} | ${sessionScope.email}
        </p>
    </div>

    <!-- EDUCATION -->
    <div class="section">
        <h2 class="section-title">Education</h2>
	        <div class="section-content">
	            ${sessionScope.education}
	        </div>
    </div>

    <!-- SKILLS -->
    <c:if test="${not empty skills}">
        <div class="section">
            <h2 class="section-title">Skills</h2>
	            <div class="section-content">
	                ${sessionScope.skills}
	            </div>
        </div>
    </c:if>

    <!-- PROJECTS -->
    <c:if test="${not empty projects}">
        <div class="section">
            <h2 class="section-title">Projects</h2>
	            <div class="section-content">
	                ${sessionScope.projects}
	            </div>
        </div>
    </c:if>

    <!-- LINKS -->
    <c:if test="${not empty git or not empty linkedin}">
        <div class="section">
            <h2 class="section-title">Links</h2>
            
            <div class="links-content">
                <c:if test="${not empty git}">
                    <p><strong>GitHub: </strong>${sessionScope.git}</p>
                </c:if>
                
                <c:if test="${not empty linkedin}">
                    <p><strong>LinkedIn:</strong> ${sessionScope.linkedin}</p>
                </c:if>
                
            </div>
        </div>
        
    </c:if>
</div>
<c:if test="${not isPdf}">
    <div class="pdf-btn-wrapper">
        <form action="${pageContext.request.contextPath}/pdf" method="post">
            <button type="submit" class="pdf-btn">Save as PDF</button>
        </form>
    </div>
</c:if>



</body>
</html>