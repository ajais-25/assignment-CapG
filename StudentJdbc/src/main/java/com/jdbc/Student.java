package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Student {

	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/jdbc";
		String username = "root";
		String password = "root";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con =  DriverManager.getConnection(url, username, password);
			
			PreparedStatement ps1 = con.prepareStatement("INSERT INTO Student VALUES (?, ?, ?)");
			PreparedStatement ps2 = con.prepareStatement("UPDATE Student SET marks = ? WHERE id = ?");
			PreparedStatement ps3 = con.prepareStatement("DELETE FROM Student WHERE id = ?");
			PreparedStatement ps4 = con.prepareStatement("SELECT * FROM Student");
			
			do {
				System.out.println("Enter your choice");
				System.out.println("1. Add Student");
				System.out.println("2. Update Student");
				System.out.println("3. Delete Student");
				System.out.println("4. View All Students");
				System.out.println("Any other to 'exit'");
				System.out.println("\nEnter your choice");				
				int choice = sc.nextInt();
				
				switch(choice) {
					case 1: {
						System.out.println("Enter student details");
						System.out.println("Enter Student id");
						int id = sc.nextInt();
						sc.nextLine();
						System.out.println("Enter Student name");
						String name = sc.nextLine();
						System.out.println("Enter Student marks");
						double marks = sc.nextDouble();
						sc.nextLine();
						
						ps1.setInt(1, id);
						ps1.setString(2, name);
						ps1.setDouble(3, marks);
						
						int res = ps1.executeUpdate();
						
						if(res == 0)
							System.out.println("Error while inserting Student");
						else
							System.out.println("Student Inserted successfully");
						
						
						break;
					}
					case 2:{
						System.out.println("Enter the id of the Student to update the marks");
						int id = sc.nextInt();
						System.out.println("Enter the Student marks");
						double marks = sc.nextDouble();
						
						ps2.setDouble(1, marks);
						ps2.setInt(2, id);
						
						int res = ps2.executeUpdate();
						
						if(res == 0)
							System.out.println("Error while updating Student marks");
						else
							System.out.println("Student marks updated successfully");
						
						break;
					}
					case 3: {
						System.out.println("Enter the id of the Student for Deletion");
						int id = sc.nextInt();
						
						ps3.setInt(1, id);
						
						int res = ps3.executeUpdate();
						
						if(res == 0)
							System.out.println("Error while deleting Student");
						else
							System.out.println("Student Deleted successfully");
						
						break;
					}
					case 4: {
						System.out.println("All Students\n");
						System.out.println("--------------------------------------------------------------");
						
						ResultSet rs = ps4.executeQuery();
						
						if(rs.next()) {
							do {
								System.out.println(rs.getInt(1) + ". " + rs.getString(2) + ", " + rs.getDouble(3));								
							} while(rs.next());
						} else {
							System.out.println("Error while fetching Students");
						}
						
						System.out.println("--------------------------------------------------------------\n");
						
						break;
					}
					default: {
						System.out.println("------Exiting------");
						System.exit(0);
					}
				}
				
			} while (true);
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
