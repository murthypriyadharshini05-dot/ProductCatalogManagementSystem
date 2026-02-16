<%@ page language="java" contentType="text/html; charset=UTF-8"

    pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>View Product</title>

</head>

<body>

<form action="MainServlet" method="post">

    <input type="hidden" name="operation" value="viewRecord">



    Product Name: <input type="text" name="productName"><br>

    Added Date: <input type="date" name="addedDate"><br>



    <input type="submit" value="ViewProduct">

</form>



</body>

</html>

