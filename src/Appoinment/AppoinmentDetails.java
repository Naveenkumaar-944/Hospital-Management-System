package Appoinment;
import java.awt.List;
import java.sql.*;
import java.util.ArrayList;

import Doctor.Doctor;
import Patient.patient_details;

public class AppoinmentDetails {
	
	public String check(int patient_id, String doctor_name) throws SQLException {
		
		//doctor
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/doctor", "root", "123456");
		PreparedStatement st1= c.prepareStatement("select * from doctor where doctor_name=?");
		st1.setString(1, doctor_name);
		ResultSet rs1=st1.executeQuery();
		if(!rs1.next()) {
			return "Doctor not found";
		}
		int doctor_id=rs1.getInt("doctor_id");
		String doctor_specialization=rs1.getString("doctor_specialization");
		String doctor_phone=rs1.getString("doctor_phone");
		
		
		//patient
		Connection c1=DriverManager.getConnection("jdbc:mysql://localhost:3306/doctor", "root", "123456");
		PreparedStatement st2= c1.prepareStatement("select * from patient where patient_id=?");
		st2.setInt(1, patient_id);
		ResultSet rs2=st2.executeQuery();
		if(!rs2.next()) {
			return "Patient not found";
		}
		String patient_name=rs2.getString("patient_name");
		String patient_gender=rs2.getString("patient_gender");
		String patient_age=rs2.getString("patient_age");
		String patient_phone=rs2.getString("patient_contact_number");
		String patient_disease=rs2.getString("patient_disease");
		
		
		
		//token
		PreparedStatement st3 = c.prepareStatement(
			    "SELECT IFNULL(MAX(token), 0) + 1 FROM appointment"
			);

			ResultSet rs3 = st3.executeQuery();

			int token = 1;

			if (rs3.next()) {
			    token = rs3.getInt(1);
			}
		
		//appoinment insert
		Connection c2=DriverManager.getConnection("jdbc:mysql://localhost:3306/doctor", "root", "123456");
		PreparedStatement st4= c2.prepareStatement("insert into appointment (token, patient_id, patient_name, patient_gender, patient_age, patient_phone, patient_disease, doctor_id,doctor_name,doctor_specialization,doctor_phone) values(?,?,?,?,?,?,?,?,?,?,?)");
		st4.setInt(1, token);
		st4.setInt(2, patient_id);
		st4.setString(3, patient_name);
		st4.setString(4, patient_gender);
		st4.setString(5, patient_age);
		st4.setString(6, patient_phone);
		st4.setString(7, patient_disease);
		st4.setInt(8, doctor_id);
		st4.setString(9, doctor_name);
		st4.setString(10, doctor_specialization);
		st4.setString(11, doctor_phone);
		
		st4.executeUpdate();
	
		
		return "appoinment booked";
	}
	public void get() throws SQLException {
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/doctor", "root", "123456");
		PreparedStatement st1= c.prepareStatement("select * from appointment");
		ResultSet rs1=st1.executeQuery();
		
		while(rs1.next()) {
			int token=rs1.getInt("token");
			int patient_id=rs1.getInt("patient_id");
			String patient_name=rs1.getString("patient_name");
			String patient_gender=rs1.getString("patient_gender");
			String patient_age=rs1.getString("patient_age");
			String patient_phone=rs1.getString("patient_phone");
			String patient_disease=rs1.getString("patient_disease");
			int doctor_id=rs1.getInt("doctor_id");
			String doctor_name=rs1.getString("doctor_name");
			String doctor_specialization=rs1.getString("doctor_specialization");
			String doctor_phone=rs1.getString("doctor_phone");
			
			 System.out.println("Token: " + token);
		        System.out.println("Patient ID: " + patient_id);
		        System.out.println("Patient Name: " + patient_name);
		        System.out.println("Gender: " + patient_gender);
		        System.out.println("Age: " + patient_age);
		        System.out.println("Phone: " + patient_phone);
		        System.out.println("Disease: " + patient_disease);
		        System.out.println("Doctor ID: " + doctor_id);
		        System.out.println("Doctor Name: " + doctor_name);
		        System.out.println("Doctor phone: " + doctor_phone);
		        System.out.println("Doctor specialization: " + doctor_specialization);
			
		}
	}
	
	public void getToken(int token) throws SQLException {
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/doctor", "root", "123456");
		PreparedStatement st1= c.prepareStatement("select * from appointment where token=?");
		st1.setInt(1, token);
		ResultSet rs1=st1.executeQuery();
		
		while(rs1.next()) {
			int patient_id=rs1.getInt("patient_id");
			String patient_name=rs1.getString("patient_name");
			String patient_gender=rs1.getString("patient_gender");
			String patient_age=rs1.getString("patient_age");
			String patient_phone=rs1.getString("patient_phone");
			String patient_disease=rs1.getString("patient_disease");
			int doctor_id=rs1.getInt("doctor_id");
			String doctor_name=rs1.getString("doctor_name");
			String doctor_specialization=rs1.getString("doctor_specialization");
			String doctor_phone=rs1.getString("doctor_phone");
			
			System.out.println("Token: " + token);
		        System.out.println("Patient ID: " + patient_id);
		        System.out.println("Patient Name: " + patient_name);
		        System.out.println("Gender: " + patient_gender);
		        System.out.println("Age: " + patient_age);
		        System.out.println("Phone: " + patient_phone);
		        System.out.println("Disease: " + patient_disease);
		        System.out.println("Doctor ID: " + doctor_id);
		        System.out.println("Doctor Name: " + doctor_name);
		        System.out.println("Doctor phone: " + doctor_phone);
		        System.out.println("Doctor specialization: " + doctor_specialization);
			
		}
	}
	
	
	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		AppoinmentDetails obj1=new AppoinmentDetails();
		patient_details obj2=new patient_details();
//		obj1.getToken(1); 
//		obj1.get();
//		obj1.check(1,"Kavin");
//		obj1.check(2,"Abishek");
//		obj1.check(3,"Naveen");
//		obj1.check(4,"Kavin");
		
//		obj1.check(1, "Abishek");
		
		
//		obj1.get();
		obj1.getToken(3);
	}

}
