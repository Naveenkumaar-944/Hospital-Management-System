package Patient;

public class patient{
    private int patient_id;
    private String patient_name;
    private String patient_gender;
    private String patient_age;
    private String Patient_date_of_birth;
    private String patient_contact_number;
    private String patient_disease;
    public String getPatient_disease() {
		return patient_disease;
	}

	public void setPatient_disease(String patient_disease) {
		this.patient_disease = patient_disease;
	}

	private String email_id;
    private String address;
    private String emergency_contact_person;
    private String emergency_contact_number;

    public String getPatient_date_of_birth() {
        return Patient_date_of_birth;
    }

    public void setPatient_date_of_birth(String patient_date_of_birth) {
        Patient_date_of_birth = patient_date_of_birth;
    }

    public String getPatient_contact_number() {
        return patient_contact_number;
    }

    public void setPatient_contact_number(String patient_contact_number) {
        this.patient_contact_number = patient_contact_number;
    }

    public String getEmail_id() {
        return email_id;
    }

    public void setEmail_id(String email_id) {
        this.email_id = email_id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmergency_contact_person() {
        return emergency_contact_person;
    }

    public void setEmergency_contact_person(String emergency_contact_person) {
        this.emergency_contact_person = emergency_contact_person;
    }

    public String getEmergency_contact_number() {
        return emergency_contact_number;
    }

    public void setEmergency_contact_number(String emergency_contact_number) {
        this.emergency_contact_number = emergency_contact_number;
    }

    public String getPatient_age() {
        return patient_age;
    }

    public void setPatient_age(String patient_age) {
        this.patient_age = patient_age;
    }

    public String getPatient_name() {
        return patient_name;
    }

    public void setPatient_name(String patient_name) {
        this.patient_name = patient_name;
    }

    public int getPatient_id() {
        return patient_id;
    }

    public void setPatient_id(int patient_id2) {
        this.patient_id = patient_id2;
    }

    public String getPatient_gender() {
        return patient_gender;
    }

   

    public patient(int patient_id, String patient_name, String patient_gender, String patient_age,
			String patient_date_of_birth, String patient_contact_number, String patient_disease, String email_id,
			String address, String emergency_contact_person, String emergency_contact_number) {
		super();
		this.patient_id = patient_id;
		this.patient_name = patient_name;
		this.patient_gender = patient_gender;
		this.patient_age = patient_age;
		Patient_date_of_birth = patient_date_of_birth;
		this.patient_contact_number = patient_contact_number;
		this.patient_disease = patient_disease;
		this.email_id = email_id;
		this.address = address;
		this.emergency_contact_person = emergency_contact_person;
		this.emergency_contact_number = emergency_contact_number;
	}

	public patient() {
    }

    public void setPatient_gender(String patient_gender) {
        this.patient_gender = patient_gender;

    }

	@Override
	public String toString() {
		return "patient [patient_id=" + patient_id + ", patient_name=" + patient_name + ", patient_gender="
				+ patient_gender + ", patient_age=" + patient_age + ", Patient_date_of_birth=" + Patient_date_of_birth
				+ ", patient_contact_number=" + patient_contact_number + ", patient_disease=" + patient_disease
				+ ", email_id=" + email_id + ", address=" + address + ", emergency_contact_person="
				+ emergency_contact_person + ", emergency_contact_number=" + emergency_contact_number + "]";
	}

  
    
}