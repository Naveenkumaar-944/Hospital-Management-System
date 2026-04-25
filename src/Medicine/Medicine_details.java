package Medicine;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Medicine_details {
	ArrayList<Medicine> med=new ArrayList<Medicine>();
	ArrayList<String> find=new ArrayList<String>();
	
	public String add(String disease, String medicine) throws SQLException {
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/doctor", "root", "123456");
		PreparedStatement st1=c.prepareStatement("insert into medicine (disease, medicine) values (?,?)");
		
		st1.setString(1, disease);
		st1.setString(2, medicine);
		st1.executeUpdate();
		
		return "Added...";
	}
	
	public ArrayList<String> find(String disease) throws SQLException {
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/doctor", "root", "123456");
		PreparedStatement st1=c.prepareStatement("Select * from medicine where disease=?");
		st1.setString(1, disease);
		ResultSet re1=st1.executeQuery();
		
		while(re1.next()) {
			String medicine=re1.getString("medicine");
			find.add(medicine);
		}
		return find;
	}
	public ArrayList<Medicine> view() throws SQLException {
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/doctor", "root", "123456");
		PreparedStatement st2=c.prepareStatement("select * from medicine");
		ResultSet re2=st2.executeQuery();
		
		while(re2.next()) {
			String disease=re2.getString("disease");
			String medicine=re2.getString("medicine");
			
			Medicine me=new Medicine(disease, medicine);
			med.add(me);
		}
		return med;
	}
	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		Medicine_details md=new Medicine_details();
		
//		System.out.println(md.view());
//		System.out.println(md.find("fever"));
		
		md.add("Diabetes", "Biguanides");
	}

}
