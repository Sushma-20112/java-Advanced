package Ex5;


import java.sql.*; 

import java.util.Scanner; 

 

public class test5{ 
public static void main(String[] args) throws Exception { 

Scanner sc = new Scanner(System.in); 

Class.forName("com.mysql.cj.jdbc.Driver"); 

Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/class", "root", "root"); 

Statement stmt = con.createStatement(); 

 

while (true) { 

System.out.println("1. Insert 2. Delete 3. Search 4. Average 5. display 6.Exit"); 

System.out.print("Enter your choice: "); 

int choice = sc.nextInt(); 

sc.nextLine(); 

 

switch (choice) { 

case 1: 

System.out.println("Insert the values:"); 

String name = sc.next(); 

int rollno = sc.nextInt(); 

int m1 = sc.nextInt(); 

int m2 = sc.nextInt(); 

int m3 = sc.nextInt(); 

int m4 = sc.nextInt(); 

int m5 = sc.nextInt(); 

String q1 = "INSERT INTO student VALUES('" + name + "', '" + rollno + "', '" + 

m1 + "', '" + m2 + "','" + m3 + "','" + m4 + "','" + m5 + "')"; 

int x = stmt.executeUpdate(q1); 

if (x > 0) 

System.out.println("Successfully inserted"); 

else 

System.out.println("Insertion failed"); 

break; 

 

case 2: 

System.out.println("DELETE...."); 

name = sc.next(); 

rollno = sc.nextInt(); 

String q2 = "DELETE FROM student WHERE name = '" + name + "' AND rollno = '" + rollno + "'"; 

int x1 = stmt.executeUpdate(q2); 

if (x1 > 0) 

System.out.println("Successfully deleted"); 

else 

System.out.println("Deletion failed"); 

break; 

 

case 3: 

System.out.println("SEARCH...."); 

name = sc.next(); 

rollno = sc.nextInt(); 

String q3 = "SELECT * FROM student WHERE name = '" + name + "' AND rollno = " + rollno; 

ResultSet rs = stmt.executeQuery(q3); 

if (rs.next()) { 

System.out.println("Student found:"); 

System.out.println("Name: " + rs.getString("NAME")); 

System.out.println("Roll No: " + rs.getInt("ROLLNO")); 

System.out.println("Marks: " + rs.getInt("M1") + ", " + rs.getInt("M2") + ", " + 

rs.getInt("M3") + ", " + rs.getInt("M4") + ", " + 

rs.getInt("M5")); 

} else { 

System.out.println("Student not found."); 

} 

rs.close(); 

break; 

 

case 4: 

System.out.println("AVERAGE...."); 

name = sc.next(); 

rollno = sc.nextInt(); 

String q4 = "SELECT M1, M2, M3, M4, M5 FROM student WHERE name = '" + name + "' AND rollno = " + rollno; 

rs = stmt.executeQuery(q4); 

if (rs.next()) { 

int total = rs.getInt("M1") + rs.getInt("M2") + rs.getInt("M3") + 

rs.getInt("M4") + rs.getInt("M5"); 

double average = total / 6.0; 

System.out.println("Average marks: " + average); 

} else { 

System.out.println("Student not found."); 

} 

rs.close(); 

break; 

 

case 5: 
	
	System.out.println("display...."); 

	String q5="SELECT * FROM student ORDER BY rollno DESC";

	 rs = stmt.executeQuery(q5); 

	if (rs.next()) { 

	System.out.println("Student found:"); 

	System.out.println("Name: " + rs.getString("NAME")); 

	System.out.println("Roll No: " + rs.getInt("ROLLNO")); 

	System.out.println("Marks: " + rs.getInt("M1") + ", " + rs.getInt("M2") + ", " + 

	rs.getInt("M3") + ", " + rs.getInt("M4") + ", " + 

	rs.getInt("M5")); 

	} else { 
		

			System.out.println("Student not found."); 

			} 

			rs.close(); 


	case 6:
        // Exit the program
        System.out.println("Exiting...");
        stmt.close();
        con.close();
        sc.close();
        return;



default: 

System.out.println("Invalid choice...."); 

break; 

} 

} 

} 

} 

