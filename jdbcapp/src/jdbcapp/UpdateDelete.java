package jdbcapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import oracle.jdbc.driver.OracleDriver;

public class UpdateDelete {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
		
		
		
		
		DriverManager.registerDriver(new OracleDriver());
		String url = "jdbc:oracle:thin:@10.33.54.43:1521:xe";
		Connection conn = DriverManager.getConnection(url,"abhilakshya","12345");
		System.out.println("connected");
		
		String qry = "update customer set name = ? where code = ? ";
		
		PreparedStatement pst = conn.prepareStatement(qry);
		pst.setString(1,"pavani");
		pst.setInt(2, 100);
		
		int rows = pst.executeUpdate();
		
		if(rows>0)
			System.out.println("Updated " + rows);
		else 
			System.out.println("not updtated");
		
		String del = "delete from customer where code = ? ";
		pst = conn.prepareStatement(del);
		pst.setInt(1, 301);
		rows = pst.executeUpdate();
		
		if(rows >0)
			System.out.println("deleted " + rows);
		else 
			System.out.println("Not delteed");
		
		String sel = "select * from customer";
		pst = conn.prepareStatement(sel);
		ResultSet rs = pst.executeQuery();
		
		while(rs.next())
		{
			System.out.println(rs.getInt(1) + " " + rs.getString(2));
		}
		
		
		conn.close();
			
			
		

	}

}
