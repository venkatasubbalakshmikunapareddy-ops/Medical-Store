package com.app.controller;

import java.io.IOException;

import com.app.dao.MedicineDAO;
import com.app.dao.MedicineDAOImpl;
import com.app.model.Medicine;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateStockServlet")
public class UpdateStockServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int medId = Integer.parseInt(request.getParameter("medId"));
            int stock = Integer.parseInt(request.getParameter("stockQuantity"));

            MedicineDAO dao = new MedicineDAOImpl();

            Medicine med = dao.getMedicineById(medId);

            med.setStockQuantity(stock);

            boolean status = dao.updateMedicine(med);

            if(status){
                response.sendRedirect("manageStock.jsp?msg=updated");
            }else{
                response.sendRedirect("manageStock.jsp?msg=failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}