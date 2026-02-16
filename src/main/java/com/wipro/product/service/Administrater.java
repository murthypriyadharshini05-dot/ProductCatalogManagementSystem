package com.wipro.product.service;

import java.util.Date;
import java.util.List;

import com.wipro.product.bean.ProductBean;
import com.wipro.product.dao.ProductDAO;

public class Administrater {
public String addRecord(ProductBean bean) {
ProductDAO dao=new ProductDAO();
if(bean==null||bean.getProductName()==null||bean.getAddedDate()==null) {
return "Invalid";
}
if(bean.getProductName().length()<2) {
return "Invalid Product name";
}
if(bean.getPrice()<=0) {

return "Invalid price";
}
if(bean.getStock()<0) {
return "Invalid Stock value";
}
if(dao.recordExists(bean.getProductName(),bean.getAddedDate())) {
return "Already exist";
}
String ProductID=dao.generateProductID(bean.getProductName(),bean.getAddedDate());
bean.setProductId(ProductID);
String status = dao.createRecord( bean);
return status;

}
public ProductBean viewRecord(String productName, Date addedDate) {

    ProductDAO dao = new ProductDAO();
    ProductBean bean = dao.fetchRecord(productName, addedDate);

    return bean;
}

public List<ProductBean>viewAllRecords(){

    ProductDAO dao = new ProductDAO();
    List<ProductBean> productList=dao.fetchAllRecords();
    return productList;
}
}