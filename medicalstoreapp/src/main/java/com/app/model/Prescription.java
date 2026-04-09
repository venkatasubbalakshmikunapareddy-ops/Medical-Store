package com.app.model;

import java.util.Date;

public class Prescription {
    private int prescriptionId;
    private int customerId;
    private String doctorName;
    private String hospitalName;
    private String prescriptionFile;
    private String status;
    private Date uploadDate;
	public int getPrescriptionId() {
		return prescriptionId;
	}
	public void setPrescriptionId(int prescriptionId) {
		this.prescriptionId = prescriptionId;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getHospitalName() {
		return hospitalName;
	}
	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}
	public String getPrescriptionFile() {
		return prescriptionFile;
	}
	public void setPrescriptionFile(String prescriptionFile) {
		this.prescriptionFile = prescriptionFile;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Date getUploadDate() {
		return uploadDate;
	}
	public void setUploadDate(Date uploadDate) {
		this.uploadDate = uploadDate;
	}
	
	
	public Prescription() {}
	
	public Prescription(int prescriptionId, int customerId, String doctorName, String hospitalName,
			String prescriptionFile, String status, Date uploadDate) {
		super();
		this.prescriptionId = prescriptionId;
		this.customerId = customerId;
		this.doctorName = doctorName;
		this.hospitalName = hospitalName;
		this.prescriptionFile = prescriptionFile;
		this.status = status;
		this.uploadDate = uploadDate;
	}
    
    // constructors, getters, setters
}