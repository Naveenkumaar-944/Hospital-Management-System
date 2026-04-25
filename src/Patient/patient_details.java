package Patient;

import java.sql.*;
import java.util.*;

import Doctor.Doctor;

public class patient_details {
 
   public ArrayList<patient> list = new ArrayList<>();

    public List<patient> view() throws SQLException {
        Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/doctor", "root", "123456");
		Statement st= c.createStatement();
		ResultSet rs=st.executeQuery("select * from patient");
		while(rs.next()) {
			int id=rs.getInt("patient_id");
			String name=rs.getString("patient_name");
			String gender=rs.getString("patient_gender");
			String age=rs.getString("patient_age");
			String date_of_birth=rs.getString("patient_date_of_birth");
			String contact_number=rs.getString("patient_contact_number");
			String Patient_disease = rs.getString("patient_disease");
			String emailid=rs.getString("email_id");
			String Address=rs.getString("address");
			String Emergency_contact_person=rs.getString("emergency_contact_person");
			String Emergency_contact_number=rs.getString("emergency_contact_number");
			patient obj=new patient(id, name, gender, age,date_of_birth,contact_number,Patient_disease,emailid,Address,Emergency_contact_person,Emergency_contact_number);
			list.add(obj);
		}
        return list;
    }
    
    public String add(int patient_id, String patient_name, String patient_gender, String patient_date_of_birth, String patient_age, String patient_disease, String patient_contact_number, String email_id, String address, String emergency_contact_person, String emergency_contact_number) throws SQLException {
        Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/doctor", "root", "123456");
        PreparedStatement st= c.prepareStatement("insert into patient (patient_id, patient_name, patient_gender, patient_age ,patient_date_of_birth, patient_disease, patient_contact_number, email_id, address, emergency_contact_person, emergency_contact_number) values (?,?,?,?,?,?,?,?,?,?,?)");
        
        st.setInt(1, patient_id);
        st.setString(2, patient_name);
        st.setString(3, patient_gender);
        st.setString(4, patient_age);
        st.setString(5, patient_date_of_birth);
        st.setString(6, patient_disease);
        st.setString(7, patient_contact_number);
        st.setString(8, email_id);
        st.setString(9, address);
        st.setString(10, emergency_contact_person);
        st.setString(11, emergency_contact_number);
        st.executeUpdate();
        return "Added";
    }
  

    public String update(int patient_id, String patient_name, String patient_gender,
            String patient_date_of_birth, String patient_age,
            String patient_disease, String patient_contact_number,
            String email_id, String address,
            String emergency_contact_person,
            String emergency_contact_number) throws SQLException {

    	Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/doctor", "root", "123456");
    	PreparedStatement st = c.prepareStatement("update patient SET patient_name=?, patient_gender=?, patient_date_of_birth=?, " + "patient_age=?, patient_disease=?, patient_contact_number=?, email_id=?, " + "address=?, emergency_contact_person=?, emergency_contact_number=? " +"WHERE patient_id=?");

    	st.setString(1, patient_name);
    	st.setString(2, patient_gender);
    	st.setString(3, patient_date_of_birth);
    	st.setString(4, patient_age);
    	st.setString(5, patient_disease);
    	st.setString(6, patient_contact_number);
    	st.setString(7, email_id);
		st.setString(8, address);
		st.setString(9, emergency_contact_person);
		st.setString(10, emergency_contact_number);
		st.setInt(11, patient_id);
	
		int rows = st.executeUpdate();
		
		if (rows > 0) {
		return "Updated Successfully 👍";
		} 
		else {
		return "Patient Not Found ❌";
		}
}

    public String delete(int patient_id) throws SQLException {
        Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/doctor", "root", "123456");
        PreparedStatement st = c.prepareStatement("DELETE FROM patient WHERE patient_id=?");

        st.setInt(1, patient_id);

        int rows = st.executeUpdate();

        if (rows > 0) {
            return "Deleted Successfully 👍";
        } else {
            return "Patient Not Found ❌";
        }
    }

    public static void main(String[] args) throws SQLException {
       
            patient_details pts = new patient_details();
//            	System.out.println(pts.add(1, "Naveen", "male", "10-09-2004", "35", "fever","495995", "naveen@gmail.com","salem", "abishek", "9688676748"));
//                pts.add( 2, "Ragul", "male", "04-09-2004", "30","back pain", "4757559", "kavin@gmail.com","trichy", "sanjay", "9688676748");
//                pts.add( 3, "kishore", "male", "14-03-2001", "36","headache", "4757559", "kishore@gmail.com","namakal", "kumar", "96876748");

//                System.out.println(pts.add( 5, "Mounesh", "male", "08-10-2001", "24", "Cold","98575683", "mounesh@gmail.com","Madurai", "Naveen", "94894749849"));
                
               pts.delete(5);
               System.out.println(pts.view());
//               System.out.println(pts.view());

            

   }                
 
    }
