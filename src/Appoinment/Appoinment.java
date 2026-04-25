package Appoinment;

public class Appoinment {
	private int patient_id;
	private String doctor_name;
	private int token;
	public int getPatient_id1() {
		return patient_id;
	}
	public void setPatient_id1(int patient_id) {
		this.patient_id = patient_id;
	}
	public int getToken() {
		return token;
	}
	public void setToken(int token) {
		this.token = token;
	}
	public String getDoctor_name() {
		return doctor_name;
	}
	public void setDoctor_name(String doctor_name) {
		this.doctor_name = doctor_name;
	}
	
	public Appoinment(int patient_id, String doctor_name, int token) {
		super();
		this.patient_id = patient_id;
		this.doctor_name = doctor_name;
		this.token=token;
	}
	@Override
	public String toString() {
		return "Appoinment [Token=" + token +", patient_id=" + patient_id + ", doctor_name=" + doctor_name + "]";
	}
	
}
