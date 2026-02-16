package com.wipro.product.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.wipro.product.bean.ProductBean;
import com.wipro.product.util.DBUtil;

public class ProductDAO {

 
    public int generateSequenceNumber() {

        String query = "SELECT productId_seq1.NEXTVAL FROM dual";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

   
    public String createRecord(ProductBean bean) {

        String query = "INSERT INTO PRODUCT_TB VALUES (?,?,?,?,?,?,?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, bean.getProductId());
            ps.setString(2, bean.getProductName());
            ps.setString(3, bean.getCategory());
            ps.setDouble(4, bean.getPrice());
            ps.setInt(5, bean.getStock());

            // util.Date → sql.Date
            ps.setDate(6, new java.sql.Date(bean.getAddedDate().getTime()));

            ps.setString(7, bean.getRemarks());
            ps.executeUpdate();

            return bean.getProductId();

        } catch (Exception e) {
            e.printStackTrace();
            return "FAIL";
        }
    }

   
    public ProductBean fetchRecord(String productName, Date addedDate) {

    	String query = "SELECT * FROM PRODUCT_TB WHERE PRODUCTNAME=? AND TRUNC(ADDED_DATE)=TRUNC(?)";


        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, productName);
            ps.setDate(2, new java.sql.Date(addedDate.getTime()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                ProductBean pb = new ProductBean();
                pb.setProductId(rs.getString("PRODUCTID"));
                pb.setProductName(rs.getString("PRODUCTNAME"));
                pb.setCategory(rs.getString("CATEGORY"));
                pb.setPrice(rs.getDouble("PRICE"));
                pb.setStock(rs.getInt("STOCK"));

                // sql.Date → util.Date
                pb.setAddedDate(new Date(rs.getDate("ADDED_DATE").getTime()));

                pb.setRemarks(rs.getString("REMARKS"));
                return pb;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ==============================
    // Check record exists
    // ==============================
    public boolean recordExists(String productName, Date addedDate) {

    	String query = 
    			"SELECT COUNT(*) FROM PRODUCT_TB WHERE PRODUCTNAME=? AND TRUNC(ADDED_DATE)=TRUNC(?)";


        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, productName);
            ps.setDate(2, new java.sql.Date(addedDate.getTime()));

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ==============================
    // Fetch all records
    // ==============================
    public List<ProductBean> fetchAllRecords() {

        List<ProductBean> list = new ArrayList<>();
        String query = "SELECT * FROM PRODUCT_TB";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ProductBean pb = new ProductBean();
                pb.setProductId(rs.getString("PRODUCTID"));
                pb.setProductName(rs.getString("PRODUCTNAME"));
                pb.setCategory(rs.getString("CATEGORY"));
                pb.setPrice(rs.getDouble("PRICE"));
                pb.setStock(rs.getInt("STOCK"));

                pb.setAddedDate((new Date(rs.getDate("ADDED_DATE").getTime())));

                pb.setRemarks(rs.getString("REMARKS"));
                list.add(pb);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

   
    public String generateProductID(String productName, Date addedDate) {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String datePart = sdf.format(addedDate);

        String namePart = productName.substring(0, 2).toUpperCase();
        int seq = generateSequenceNumber();

        return datePart + namePart + String.format("%02d", seq);
    }
}

