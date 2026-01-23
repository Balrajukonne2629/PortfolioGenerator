<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/index.css">

<title>Portfolio Generator</title>

</head>
<body>

<form action="portfolio" method="post">
<h1>Enter the following details:</h1>
<div class="basic">
	<label>Name:</label><input type="text" name="name" required>
	<label>contact number:</label><input type="text" pattern="\d{10}" name="number" required>
	<label>email:</label><input type="email" name="email" required>
	<label class="subhead">Links:</label>
	<label>GitHub:</label>
<input type="url" name="git">
<label>LinkedIn:</label>
<input type="url" name="linkedin">

	
</div>
<div class="type">
	<label class="subhead">Select the type of the resume:</label>
		<div class="radio-group">
			<label>Student </label><input type="radio" name="role" required id="student" value="student" >
			<label>Professional </label><input type="radio" name="role" id="professional" value="professional">
		</div>
</div>
<div class="common">
	<label> Education:</label><textarea rows=2 cols=30 name="education"></textarea>
	<label>Projects:</label><textarea rows=4 cols=30  name="projects"></textarea>
	<em>(optional for student type*)</em>
	<label>Skills:</label><textarea rows=3 cols=30 name="skills"></textarea>
</div>
<div class="conditional">
	
	<h4>The below fields are mandatory for Professionals*</h4>
	<label> Experience:</label><textarea rows=3 cols=30 name="experience"></textarea>
	<label>Professional Summary</label><textarea rows=4 cols=30 name="summary"></textarea>
	<p class="error">
    	<%= (request.getAttribute("errorMessage") == null) ? "" : request.getAttribute("errorMessage") %>
	</p>
</div>
<input type="submit" name="submit" class="submit-btn" value="Generate portfolio">
</form>

</body>
</html>