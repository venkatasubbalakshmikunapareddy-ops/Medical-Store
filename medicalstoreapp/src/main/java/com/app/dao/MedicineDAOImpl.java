package com.app.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.app.model.Medicine;
import com.app.util.DBConnection;

public class MedicineDAOImpl implements MedicineDAO {

	Connection con = null;
	PreparedStatement ps = null;
	ResultSet rs = null;

	@Override
	public boolean addMedicine(Medicine med) {

		boolean status = false;

		try {

			Connection con = DBConnection.getConnection();

			String sql = "INSERT INTO medicine(med_name, category_id, supplier_id, batch_no, manufacture_date, expiry_date, price, stock_quantity, description) VALUES(?,?,?,?,?,?,?,?,?)";

			PreparedStatement ps = con.prepareStatement(sql);

			ps.setString(1, med.getMedName());
			ps.setInt(2, med.getCategoryId());
			ps.setInt(3, med.getSupplierId());
			ps.setString(4, med.getBatchNo());

			// Convert java.util.Date to java.sql.Date
			java.sql.Date mfgDate = new java.sql.Date(med.getManufactureDate().getTime());
			java.sql.Date expDate = new java.sql.Date(med.getExpiryDate().getTime());

			ps.setDate(5, mfgDate);
			ps.setDate(6, expDate);

			ps.setDouble(7, med.getPrice());
			ps.setInt(8, med.getStockQuantity());
			ps.setString(9, med.getDescription());

			int rows = ps.executeUpdate();

			if (rows > 0) {
				status = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	@Override
	public boolean updateMedicine(Medicine med) {
	    boolean updated = false;
	    try (Connection conn = DBConnection.getConnection()) {
	        String sql = "UPDATE medicine SET med_name=?, category_id=?, supplier_id=?, batch_no=?, manufacture_date=?, expiry_date=?, price=?, stock_quantity=?, description=? WHERE med_id=?";
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setString(1, med.getMedName());
	        ps.setInt(2, med.getCategoryId());
	        ps.setInt(3, med.getSupplierId());
	        ps.setString(4, med.getBatchNo());
	        if(med.getManufactureDate() != null)
	            ps.setDate(5, new java.sql.Date(med.getManufactureDate().getTime()));
	        else
	            ps.setDate(5, null);
	        if(med.getExpiryDate() != null)
	            ps.setDate(6, new java.sql.Date(med.getExpiryDate().getTime()));
	        else
	            ps.setDate(6, null);
	        ps.setDouble(7, med.getPrice());
	        ps.setInt(8, med.getStockQuantity());
	        ps.setString(9, med.getDescription());
	        ps.setInt(10, med.getMedId());

	        updated = ps.executeUpdate() > 0;
	        ps.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return updated;
	}
	
	
	@Override
	public boolean deleteMedicine(int medId) {
		boolean status = false;
		try {
			con = DBConnection.getConnection();
			String query = "DELETE FROM medicine WHERE med_id=?";
			ps = con.prepareStatement(query);
			ps.setInt(1, medId);
			int rows = ps.executeUpdate();
			if (rows > 0)
				status = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	@Override
	public Medicine getMedicineById(int medId) {
		Medicine med = null;
		try {
			con = DBConnection.getConnection();
			String query = "SELECT * FROM medicine WHERE med_id=?";
			ps = con.prepareStatement(query);
			ps.setInt(1, medId);
			rs = ps.executeQuery();
			if (rs.next()) {
				med = new Medicine();
				med.setMedId(rs.getInt("med_id"));
				med.setMedName(rs.getString("med_name"));
				med.setCategoryId(rs.getInt("category_id"));
				med.setSupplierId(rs.getInt("supplier_id"));
				med.setBatchNo(rs.getString("batch_no"));
				med.setManufactureDate(rs.getDate("manufacture_date"));
				med.setExpiryDate(rs.getDate("expiry_date"));
				med.setPrice(rs.getDouble("price"));
				med.setStockQuantity(rs.getInt("stock_quantity"));
				med.setDescription(rs.getString("description"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return med;
	}

	@Override
	public List<Medicine> getAllMedicines() {
		List<Medicine> list = new ArrayList<>();
		try {
			con = DBConnection.getConnection();
			String query = "SELECT * FROM medicine";
			ps = con.prepareStatement(query);
			rs = ps.executeQuery();
			while (rs.next()) {
				Medicine med = new Medicine();
				med.setMedId(rs.getInt("med_id"));
				med.setMedName(rs.getString("med_name"));
				med.setCategoryId(rs.getInt("category_id"));
				med.setSupplierId(rs.getInt("supplier_id"));
				med.setBatchNo(rs.getString("batch_no"));
				med.setManufactureDate(rs.getDate("manufacture_date"));
				med.setExpiryDate(rs.getDate("expiry_date"));
				med.setPrice(rs.getDouble("price"));
				med.setStockQuantity(rs.getInt("stock_quantity"));
				med.setDescription(rs.getString("description"));
				list.add(med);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<Medicine> getLowStockMedicines(int limit) {

		List<Medicine> list = new ArrayList<>();

		try {
			con = DBConnection.getConnection();

			String sql = "SELECT * FROM medicine WHERE stock_quantity <= ?";
			ps = con.prepareStatement(sql);
			ps.setInt(1, limit);

			rs = ps.executeQuery();

			while (rs.next()) {
				Medicine m = new Medicine();

				m.setMedId(rs.getInt("med_id"));
				m.setMedName(rs.getString("med_name"));
				m.setStockQuantity(rs.getInt("stock_quantity"));

				list.add(m);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public List<Medicine> searchMedicineByName(String name) {

		List<Medicine> list = new ArrayList<>();

		try {
			con = DBConnection.getConnection();

			String sql = "SELECT * FROM medicine WHERE med_name LIKE ?";
			ps = con.prepareStatement(sql);
			ps.setString(1, "%" + name + "%");

			rs = ps.executeQuery();

			while (rs.next()) {

				Medicine m = new Medicine();

				m.setMedId(rs.getInt("med_id"));
				m.setMedName(rs.getString("med_name"));
				m.setPrice(rs.getDouble("price"));
				m.setStockQuantity(rs.getInt("stock_quantity"));

				list.add(m);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

}
