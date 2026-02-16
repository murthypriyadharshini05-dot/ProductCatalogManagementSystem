<%@ page import="com.wipro.product.bean.ProductBean" %>

<%@ page import="java.text.SimpleDateFormat" %>



<!DOCTYPE html>

<html>

<head>

    <title>Product Details</title>

</head>

<body>



<h2>Product Details</h2>



<%

ProductBean bean = (ProductBean) request.getAttribute("productBean");



if (bean == null) {

%>

    <h3>No matching records exists! Please try again!</h3>

<%

} else {



    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    String addedDateStr = "N/A";



    if (bean.getAddedDate() != null) {

        addedDateStr = sdf.format(bean.getAddedDate());

    }

%>

    <p><b>Product ID:</b> <%= bean.getProductId() %></p>

    <p><b>Product Name:</b> <%= bean.getProductName() %></p>

    <p><b>Category:</b> <%= bean.getCategory() %></p>

    <p><b>Price:</b> <%= bean.getPrice() %></p>

    <p><b>Stock:</b> <%= bean.getStock() %></p>

    <p><b>Added Date:</b> <%= addedDateStr %></p>

    <p><b>Remarks:</b> <%= bean.getRemarks() %></p>

<%

}

%>



<a href="menu.html">Back to Menu</a>



</body>

</html>