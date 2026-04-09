package com.app.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;

import com.app.dao.MedicineDAO;
import com.app.dao.MedicineDAOImpl;
import com.app.model.Medicine;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateMedicine") // must match form action
public class UpdateMedicine extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int medId = Integer.parseInt(request.getParameter("medId"));
            String name = request.getParameter("medName");
            int categoryId = Integer.parseInt(request.getParameter("categoryId"));
            int supplierId = Integer.parseInt(request.getParameter("supplierId"));
            String batchNo = request.getParameter("batchNo");

            java.util.Date mfgDate = null;
            java.util.Date expDate = null;

            if(request.getParameter("manufactureDate") != null && !request.getParameter("manufactureDate").isEmpty()) {
                mfgDate = new SimpleDateFormat("yyyy-MM-dd").parse(request.getParameter("manufactureDate"));
            }

            if(request.getParameter("expiryDate") != null && !request.getParameter("expiryDate").isEmpty()) {
                expDate = new SimpleDateFormat("yyyy-MM-dd").parse(request.getParameter("expiryDate"));
            }

            double price = Double.parseDouble(request.getParameter("price"));
            int stock = Integer.parseInt(request.getParameter("stockQuantity"));
            String description = request.getParameter("description");

            Medicine med = new Medicine();
            med.setMedId(medId);
            med.setMedName(name);
            med.setCategoryId(categoryId);
            med.setSupplierId(supplierId);
            med.setBatchNo(batchNo);
            med.setManufactureDate(mfgDate);
            med.setExpiryDate(expDate);
            med.setPrice(price);
            med.setStockQuantity(stock);
            med.setDescription(description);

            MedicineDAO dao = new MedicineDAOImpl();
            boolean updated = dao.updateMedicine(med);

            if (updated) {
                response.sendRedirect("manageMedicines.jsp?success=Medicine updated successfully");
            } else {
                response.sendRedirect("editMedicine.jsp?id=" + medId + "&error=Failed to update medicine");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("editMedicine.jsp?error=Error occurred");
        }
    }
}