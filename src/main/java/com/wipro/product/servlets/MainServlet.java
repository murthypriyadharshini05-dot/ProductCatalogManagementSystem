package com.wipro.product.servlets;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.wipro.product.bean.ProductBean;
import com.wipro.product.service.Administrater;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

private static final long serialVersionUID = 1L;
private Administrater admin = new Administrater();

    public String addRecord(HttpServletRequest request) {
        try {
            ProductBean bean = new ProductBean();

            bean.setProductName(request.getParameter("productName"));
            bean.setCategory(request.getParameter("category"));
            bean.setPrice(Double.parseDouble(request.getParameter("price")));
            bean.setStock(Integer.parseInt(request.getParameter("stock")));
            bean.setRemarks(request.getParameter("remarks"));

         
            String dateStr = request.getParameter("addedDate");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date utilDate = sdf.parse(dateStr);

            bean.setAddedDate(utilDate);

            return admin.addRecord(bean);

        } catch (Exception e) {
            e.printStackTrace();
            return "FAIL";
        }
    }

   
    public ProductBean viewRecord(HttpServletRequest request) {
        try {
            String productName = request.getParameter("productName");
            String dateStr = request.getParameter("addedDate");

            if (dateStr == null || dateStr.isEmpty()) {
                return null; // avoid parse error
            }

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date utilDate = sdf.parse(dateStr);

            return admin.viewRecord(productName, utilDate);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String operation = req.getParameter("operation");

        if ("newRecord".equals(operation)) {

            String result = addRecord(req);
            if ("FAIL".equals(result)) {
                resp.sendRedirect("error.html");
            } else {
                resp.sendRedirect("success.html");
            }

        }
        else if ("viewRecord".equals(operation)) {

            ProductBean bean = viewRecord(req);
            req.setAttribute("productBean", bean);
            req.getRequestDispatcher("/displayProduct.jsp").forward(req, resp);

        }
        else if ("viewAllRecords".equals(operation)) {

            List<ProductBean> list = admin.viewAllRecords();
            req.setAttribute("productList", list);
            req.getRequestDispatcher("/displayAllProducts.jsp").forward(req, resp);
        }
    }
}
