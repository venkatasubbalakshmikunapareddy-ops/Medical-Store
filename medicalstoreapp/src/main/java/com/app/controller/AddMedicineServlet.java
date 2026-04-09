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

@WebServlet("/AddMedicineServlet")
public class AddMedicineServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {

			String name = request.getParameter("medName");
			int categoryId = Integer.parseInt(request.getParameter("categoryId"));
			int supplierId = Integer.parseInt(request.getParameter("supplierId"));
			String batchNo = request.getParameter("batchNo");

			java.util.Date mfgDate = new SimpleDateFormat("yyyy-MM-dd")
					.parse(request.getParameter("manufactureDate"));

			java.util.Date expDate = new SimpleDateFormat("yyyy-MM-dd")
					.parse(request.getParameter("expiryDate"));

			double price = Double.parseDouble(request.getParameter("price"));
			int stock = Integer.parseInt(request.getParameter("stockQuantity"));
			String description = request.getParameter("description");

			Medicine med = new Medicine();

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

			boolean status = dao.addMedicine(med);

			if (status) {

				request.setAttribute("successMsg", "Medicine Added Successfully!");
				request.getRequestDispatcher("addMedicine.jsp").forward(request, response);

			} else {

				request.setAttribute("errorMsg", "Failed to Add Medicine!");
				request.getRequestDispatcher("addMedicine.jsp").forward(request, response);

			}

		} catch (Exception e) {

			e.printStackTrace();

		}

	}
}