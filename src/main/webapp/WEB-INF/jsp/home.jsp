<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
	<head>
		<title>Home Page</title>
		<link rel="stylesheet" href="/css/style.css">
	</head>
	
	<body>
		<div class="Heading-container">
		   <h1>Hello Everyone, This is My First Spring Boot JPA Application</h1>
		</div>
		
		<div class="msg-container">
		    <h2>${message}</h2> <br/>
		</div>
		
		<div class="main-container">
		  <div class="table-container">
			<table border="1">
				<th colspan="2" class="table-heading">Student Details</th>
				<tr>
					<th class="names">Id</th>
					<td class="data">${student.id}</td>
				</tr>
                <tr>
					<th class="names">Name</th>
					<td class="data">${student.name}</td>
				</tr>
				<tr>
					<th class="names">Mobile Number</th>
					<td class="data">${student.contact}</td>
				</tr>
				<tr>
					<th class="names">Email</th>
					<td class="data">${student.email}</td>
				</tr>
				<tr>
					<th class="names">Course</th>
					<td class="data">${student.course}</td>
				</tr>
				<tr>
					<th class="names">Address</th>
					<td class="data">${student.address}</td>
				</tr>
			  </table>
			</div>
		</div>
		
	</body>
</html>