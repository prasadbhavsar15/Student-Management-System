package student_Management_System;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection 
{
	String driver = "oracle.jdbc.OracleDriver";
	String url = "jdbc:oracle:thin:@localhost:1521:FREE";
	String uname = "[Username]";
	String pwd = "[Your Pasdword]";
	
	 public Connection getCon()
	{
		Connection con = null;
		try
		{
			Class.forName(driver);
			con = DriverManager.getConnection(url, uname, pwd);
			System.out.println("Connection Sucessfull..!!");
			
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}

}
