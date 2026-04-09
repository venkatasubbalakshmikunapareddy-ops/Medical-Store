package com.app.dao;

import java.util.List;
import com.app.model.Medicine;

public interface MedicineDAO {

    boolean addMedicine(Medicine med);
    boolean updateMedicine(Medicine med);
    boolean deleteMedicine(int medId);
    Medicine getMedicineById(int medId);
    List<Medicine> getAllMedicines();

    List<Medicine> getLowStockMedicines(int limit);

    // ADD THIS METHOD
    List<Medicine> searchMedicineByName(String name);
}