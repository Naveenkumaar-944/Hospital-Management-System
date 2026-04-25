package Medical;

public class Medical {
	
	private int token;
	private String medicine;
	public int getToken() {
		return token;
	}
	public void setToken(int token) {
		this.token = token;
	}
	
	public String getMedicine() {
		return medicine;
	}
	public void setMedicine(String medicine) {
		this.medicine = medicine;
	}
	public Medical(int token, String medicine) {
		super();
		this.token = token;
		this.medicine = medicine;
	}
	@Override
	public String toString() {
		return "Medicine [token=" + token + ", medicine=" + medicine + "]";
	}
	

}
