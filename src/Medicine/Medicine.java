package Medicine;

public class Medicine {
	private String disease;
	private String medicine;
	public String getDisease() {
		return disease;
	}
	public void setDisease(String disease) {
		this.disease = disease;
	}
	public Medicine(String disease, String medicine) {
		super();
		this.disease = disease;
		this.medicine = medicine;
	}
	public Medicine() {
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Medicine [disease=" + disease + ", medicine=" + medicine + "]";
	}
	public String getMedicine() {
		return medicine;
	}
	public void setMedicine(String medicine) {
		this.medicine = medicine;
	}
	
}
