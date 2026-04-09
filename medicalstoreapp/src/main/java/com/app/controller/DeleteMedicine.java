package com.app.controller;

import java.io.IOException;

import com.app.dao.MedicineDAO;
import com.app.dao.MedicineDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteMedicine")
public class DeleteMedicine extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int medId = Integer.parseInt(request.getParameter("medId"));
		MedicineDAO dao = new MedicineDAOImpl();
		boolean deleted = dao.deleteMedicine(medId);
		if (deleted) {
			response.sendRedirect("manageMedicines.jsp?success=Medicine deleted successfully");
		} else {
			response.sendRedirect("manageMedicines.jsp?error=Failed to delete medicine");
		}

	}

}
