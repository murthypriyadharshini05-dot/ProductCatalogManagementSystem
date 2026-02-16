
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Add Product</h2>

<form action="MainServlet" method="post">

    <input type="hidden" name="operation" value="newRecord">

    Product Name:
    <input type="text" name="productName" required><br><br>
  
    Category:
    <input type="text" name="category" required><br><br>

    Price:
    <input type="number" step="0.01" name="price" required><br><br>

    Stock:
    <input type="number" name="stock" required><br><br>

    Added Date:
    <input type="date" name="addedDate" required><br><br>
    
    Remarks:
    <input type="text" name="remarks" required><br><br>
    

    <input type="submit" value="Add Product">

</form>

</body>
</html>