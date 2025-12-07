<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome to Web world</title>
</head>
<body>
	<form action="${pageContext.request.contextPath}/add",method="get">
		<input type="text" name="input1"> <br>
		<input type="text" name="input2"> <br>
		<input type="submit">
	</form>

</body>
</html>