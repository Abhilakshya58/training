package jdbcapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import oracle.jdbc.driver.OracleDriver;

public class TestDatabase {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
		
		
		
		
		DriverManager.registerDriver(new OracleDriver());
		String url = "jdbc:oracle:thin:@10.33.54.43:1521:xe";
		Connection conn = DriverManager.getConnection(url,"abhilakshya","12345");
		System.out.println("connected");
		
		String qry = "insert into customer values(?,?)";
		
		PreparedStatement pst = conn.prepareStatement(qry);
		
		for(int i=0;i<2;i++)
		{
			System.out.println("Enter the code : ");
			int code = scanner.nextInt();
			scanner.nextLine();
			System.out.println("Enter the name: ");
			String name = scanner.nextLine();
			pst.setInt(1, code);
			pst.setString(2, name);
			int rows = pst.executeUpdate();
			System.out.println("Inserted: " + rows);
			
		}
		
		
		
		
		conn.close();
		
		

	}

}
