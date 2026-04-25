package Medical;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import Patient.patient;

public class Medical_details {
	
	public String medical(int token) throws SQLException {
		ArrayList<String> med=new ArrayList<>();
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/doctor", "root", "123456");
		
		//get disease
		PreparedStatement st1= c.prepareStatement("select * from appointment where token=?");
		st1.setInt(1, token);
		ResultSet re1=st1.executeQuery();
		
		if(!re1.next()) {
			return null;
		}
		
			int patient_id =re1.getInt("patient_id");
			String patient_name=re1.getString("patient_name");
			String patient_age=re1.getString("patient_age");
			String patient_disease=re1.getString("patient_disease");
			int doctor_id=re1.getInt("doctor_id");
			String doctor_name=re1.getString("doctor_name");
			
		//get medicine
		PreparedStatement st2= c.prepareStatement("SELECT GROUP_CONCAT(medicine SEPARATOR ', ') AS medicines FROM medicine WHERE disease = ?");
		st2.setString(1, patient_disease);
		ResultSet re2=st2.executeQuery();
		
		
		String allMedicines = "";
		if (re2.next()) {
		    allMedicines = re2.getString("medicines");
		}
		
	
		
		//set details
		PreparedStatement st4= c.prepareStatement("insert into medical_details (token, patient_name, patient_age, patient_disease, medicine, doctor_name) values(?,?,?,?,?,?)");
			st4.setInt(1, token);
			st4.setString(2, patient_name);
			st4.setString(3, patient_age);
			st4.setString(4, patient_disease);
			st4.setString(5, allMedicines);
			st4.setString(6, doctor_name);
			st4.executeUpdate();

		return "added..";
	}
	
	public void view() throws SQLException {
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/doctor", "root", "123456");
		PreparedStatement st1= c.prepareStatement("select * from medical_details");
		ResultSet rs1=st1.executeQuery();
		
		while(rs1.next()) {
			int token=rs1.getInt("token");
			String patient_name=rs1.getString("patient_name");
			String patient_age=rs1.getString("patient_age");
			String patient_disease=rs1.getString("patient_disease");
			String medicine=rs1.getString("medicine");
			String doctor_name=rs1.getString("doctor_name");
		
			
			 System.out.println("Token: " + token);
		        System.out.println("Patient Name: " + patient_name);
		        System.out.println("Age: " + patient_age);
		        System.out.println("Disease: " + patient_disease);
		        System.out.println("Medicine: " + medicine);
		        System.out.println("Doctor Name: " + doctor_name);
		}
		
		
	}
	
	public void viewbyToken(int token) throws SQLException {
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/doctor", "root", "123456");
		PreparedStatement st1= c.prepareStatement("select * from medical_details where token=?");
		st1.setInt(1, token);
		ResultSet rs1=st1.executeQuery();
		
		while(rs1.next()) {
			String patient_name=rs1.getString("patient_name");
			String patient_age=rs1.getString("patient_age");
			String patient_disease=rs1.getString("patient_disease");
			String medicine=rs1.getString("medicine");
			String doctor_name=rs1.getString("doctor_name");
		
			
			 System.out.println("Token: " + token);
		        System.out.println("Patient Name: " + patient_name);
		        System.out.println("Age: " + patient_age);
		        System.out.println("Disease: " + patient_disease);
		        System.out.println("Medicine: " + medicine);
		        System.out.println("Doctor Name: " + doctor_name);
		}
		
		
	}
	public static void main(String[] args) throws SQLException {
		Medical_details md=new Medical_details();
		
//		System.out.println(md.medical(1));
//		System.out.println(md.medical(2));
//		System.out.println(md.medical(3));
//		System.out.println(md.medical(1));
		
		md.viewbyToken(3);
//		md.view();
	}
}
