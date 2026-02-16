<%@ page import="java.util.List, java.text.SimpleDateFormat, com.wipro.product.bean.ProductBean" %>



<!DOCTYPE html>

<html>

<head>

    <title>All Products</title>

</head>

<body>



<h2>All Products</h2>



<%

List<ProductBean> list = (List<ProductBean>) request.getAttribute("productList");



if (list == null || list.isEmpty()) {

%>

    <h3>No records available!</h3>

<%

} else {

    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

%>

    <table border="1">

        <tr>

            <th>Product ID</th>

            <th>Name</th>

            <th>Category</th>

            <th>Price</th>

            <th>Stock</th>

            <th>Added Date</th>

            <th>Remarks</th>

        </tr>



<%

    for (ProductBean pb : list) {

        String addedDateStr = "N/A";

        if (pb.getAddedDate() != null) {

            addedDateStr = sdf.format(pb.getAddedDate());

        }

%>

        <tr>

            <td><%= pb.getProductId() %></td>

            <td><%= pb.getProductName() %></td>

            <td><%= pb.getCategory() %></td>

            <td><%= pb.getPrice() %></td>

            <td><%= pb.getStock() %></td>

            <td><%= addedDateStr %></td>

            <td><%= pb.getRemarks() %></td>

        </tr>

<%

    }

%>

    </table>

<%

}

%>



<br>

<a href="menu.html">Back to Menu</a>



</body>

</html>