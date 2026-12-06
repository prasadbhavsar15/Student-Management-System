package student_Management_System;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
public class Student_InfoDB 
{
	DBConnection c = new DBConnection();
	Scanner sc = new Scanner(System.in);
	
	public void insertStudent()
	{
		try
		{
			Connection con = c.getCon();
			PreparedStatement pstmt = con.prepareStatement("insert into StudentManagementSystemStudent values(?,?,?,?,?,?)");
			System.out.print("Enter Student ID :"); 
			int studentId = Integer.parseInt(sc.nextLine());
			System.out.print("Enter Student Name :");
			String studentName = sc.nextLine();
			System.out.print("Enter Student Valid E-Mail ID :");
			String email = sc.nextLine();
			System.out.print("Enter Mobile :");
			String phone =sc.nextLine();
			System.out.print("Enter Gender (Male/Female) :");
			String gender =sc.nextLine();
			System.out.print("Enter (DOB) [yyyy-mm-dd] :");
			String dob = sc.nextLine();
			java.sql.Date sqlDate = java.sql.Date.valueOf(dob);
			pstmt.setInt(1, studentId);
			pstmt.setString(2, studentName);
			pstmt.setString(3, email);
			pstmt.setString(4, phone);
			pstmt.setString(5, gender);
			pstmt.setDate(6, sqlDate);
			int rowcount =pstmt.executeUpdate();
			System.out.println("==================================");
			if(rowcount ==1)
			{
				System.out.println("Student Data Inserted!!!");
			}
			System.out.println("==================================\n");
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
	public void displayData()
	{
		try
		{
			Connection con =c.getCon();
			PreparedStatement pstmt = con.prepareStatement("select * from StudentManagementSystemStudent");
			ResultSet rs = pstmt.executeQuery();
			System.out.println("==================================");
			while (rs.next())
			{
				System.out.println("Student_Info [student_id=" + rs.getInt(1) + ", student_name=" + rs.getString(2) + ", email=" + rs.getString(3)
				+ ", phone=" + rs.getString(4) + ", gender=" + rs.getString(5) + ", dob=" + rs.getDate(6) + "]");
			}
			System.out.println("==================================\n");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public void searchByID()
	{
		try
		{
			Connection con = c.getCon();
			PreparedStatement pstmt = con.prepareStatement("select * from StudentManagementSystemStudent where STUDENT_ID =?");
			System.out.print("Enter Student ID :");
			int studentId = Integer.parseInt(sc.nextLine());
			pstmt.setInt(1, studentId);
			ResultSet rs = pstmt.executeQuery();
			System.out.println("==================================");
			if(rs.next())
			{
				System.out.println("Student_Info [student_id=" + rs.getInt(1) + ", student_name=" + rs.getString(2) + ", email=" + rs.getString(3)
				+ ", phone=" + rs.getString(4) + ", gender=" + rs.getString(5) + ", dob=" + rs.getDate(6) + "]");				
			}	
			else {
				System.out.println("Student Not Found");
			}
			System.out.println("==================================\n");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public void updateData()
	{
		try
		{
			Connection con = c.getCon();
			PreparedStatement pstmt = con.prepareStatement("UPDATE StudentManagementSystemStudent SET EMAIL = ?, PHONE = ? WHERE STUDENT_ID = ?");
			System.out.print("Enter Student ID :");
			int STUDENT_ID = Integer.parseInt(sc.nextLine());
			System.out.print("Enter Email-ID :");
			String email = sc.nextLine();
			System.out.print("Enter Phone Number :");
			String phone = sc.nextLine();
			pstmt.setString(1, email);
			pstmt.setString(2, phone);
			pstmt.setInt(3, STUDENT_ID);
			int rowcount =pstmt.executeUpdate();
			System.out.println("==================================");
			if(rowcount==1)
			{
				System.out.println("Update Sucessfull!!");
			}
			else
			{
				System.out.println("Update Not Sucess...");
			}
			System.out.println("==================================\n");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public void deleteData()
	{
		try
		{
			Connection con = c.getCon();
			PreparedStatement pstmt = con.prepareStatement("delete StudentManagementSystemStudent where STUDENT_ID=?");
			System.err.println("\nWarning this data delete permenantly...");
			System.out.print("Enter Student ID :");
			int STUDENT_ID = Integer.parseInt(sc.nextLine());
			System.out.println("Do You Want Delete [Y/N]");
			char confrim = sc.nextLine().charAt(0);
			pstmt.setInt(1, STUDENT_ID);
			int rowcount =pstmt.executeUpdate();
			System.out.println("==================================");
			if(confrim=='Y'||confrim =='y')
				
			if(rowcount == 1)
			{
				{
					System.out.println("Data Deleted Sucesfully");
				}
			}
			else
			{
				System.out.println("Data Not Deleted...\n Try Again..");
			}
			System.out.println("==================================\n");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void performOpration()
	{
		System.out.println("==================================\n STUDENT MANAGEMENT SYSTEM\n==================================\n");
		while (true)
		{
			
			System.out.println("1) Insert Student \n2) Update Student\n3) Delete Student \n4) Search Student \n5) Display Student \n6) Exit");
			int choice = Integer.parseInt(sc.nextLine());
			switch (choice)
			{
			case 1 :
			{
				insertStudent();
				break;
			}
			case 2 :
			{
				updateData();
				break;
			}
			case 3 :
			{
				deleteData();
				break;
			}
			case 4 :
			{
				searchByID();
				break;
			}
			case 5 :
			{
				displayData();
				break;
			}
			case 6 :
			{
				System.out.println("Thank You");
				System.exit(0);
				break;
			}
			default : 
			{
				System.out.println("Enter Valid choice");
				break;
			}
			}
			
		}
	}
}
