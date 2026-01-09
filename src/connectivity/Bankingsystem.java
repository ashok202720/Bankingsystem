package connectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Bankingsystem {
	   static Scanner sc=new Scanner(System.in);
	   
	   public static void creditamount(String email,Connection con) throws SQLException {
		   System.out.println("Enter Credit Amount: ");
		   int crtamt=sc.nextInt();
		   String query="update accounts set balance=balance+? where email=?";
		   PreparedStatement ps=con.prepareStatement(query);
		   ps.setInt(1, crtamt);
		   ps.setString(2, email);
		   ps.executeLargeUpdate();
		   System.out.println("Amount Credited Successfully");
	   }
	   
	   public static void debitamount(String email,Connection con) throws SQLException{
		   System.out.println("Enter Amount to Depited: ");
		   int depite=sc.nextInt();
		   String query="update accounts set balance=balance-? where email=?";
		   PreparedStatement ps=con.prepareStatement(query);
		   ps.setInt(1, depite);
		   ps.setString(2, email);
		   ps.executeLargeUpdate();
		   System.out.println("Amount Depited Successfully");
	   }
	   
	   public static void transferamount(String email,Connection con) throws SQLException {
		   System.out.println("Account to be Transfered to: ");
		   String transmail=sc.next();
		   System.out.println("Amount to be Transfered: ");
		   int transamt=sc.nextInt();
		   String query1="update accounts set balance=balance-? where email=?";
		   PreparedStatement ps1=con.prepareStatement(query1);
		   ps1.setInt(1, transamt);
		   ps1.setString(2, email);
		   String query2="update accounts set balance=balance+? where email=?";
		   PreparedStatement ps2=con.prepareStatement(query2);
		   ps2.setInt(1, transamt);
		   ps2.setString(2, transmail);
		   ps1.executeLargeUpdate();
		   ps2.executeLargeUpdate();
		   System.out.println("Amount Transfered Successfully");
	   }
	   
	   public static void checkbalance(String email,Connection con) throws SQLException {
		   String query="select balance from accounts where email=?";
		   PreparedStatement ps=con.prepareStatement(query);  
		   ps.setString(1, email);
		   ResultSet rs=ps.executeQuery();
		   rs.next();
		   System.out.println("Balance: "+rs.getInt(1));
	   }
	   
	   public static void createaccount(Connection con) throws SQLException {
			   String query="insert into accounts(name,email,pin,balance)values(?,?,?,?)";
			   System.out.println("Enter The Name: ");
			   String name=sc.next();
			   System.out.println("Enter The Email: ");
			   String email=sc.next();
			   System.out.println("Enter The Pin: ");
			   int pin=sc.nextInt();
			   System.out.println("Enter the amount: ");
			   int balance=sc.nextInt();
			   PreparedStatement ps=con.prepareStatement(query);
			   ps.setString(1, name);
			   ps.setString(2, email);
			   ps.setInt(3, pin);
			   ps.setInt(4, balance);
			   int rows=ps.executeUpdate();
			   if(rows>0) {
				   System.out.println("Account Created");
				   String query1="select account_no from accounts where email=?";
				   PreparedStatement ps1=con.prepareStatement(query1);
				   ps1.setString(1, email);
				   ResultSet rs=ps1.executeQuery();
				   rs.next();
				   System.out.println("Account number: "+rs.getInt(1));
			   }
		   }
	   
	   public static void loginaccount(Connection con) throws SQLException {
			   System.out.println("Enter mail ID: ");
			   String email=sc.next();
			   System.out.println("Enter The Pin: ");
			   int pin=sc.nextInt();
			   String query="select * from accounts where email=? and pin=?";
			   PreparedStatement ps=con.prepareStatement(query);
			   ps.setString(1, email);
			   ps.setInt(2, pin);
			   ResultSet rs=ps.executeQuery();
			   if(rs.next()) {
				   System.out.println("Logged In Successfully");
				   int choice;
				   do {
					   System.out.println("Enter the choice:\n 1.Credit \n 2.Debit \n 3.Transfer \n 4.Chech Balance \n 5.exit");
					   choice=sc.nextInt();
					   switch(choice) {
					   case 1:{
						   creditamount(email,con);
						   break;
					   }
					   case 2:{
						   debitamount(email,con);
						   break;
					   }
					   case 3:{
						   transferamount(email,con);
						   break;
					   }
					   case 4:{
						   checkbalance(email,con);
						   break;
					   }
					   case 5:{
						   System.out.println("Thank You");
						   break;
					   }
					   }
				   }while(choice!=5); {
				   }
			   }
			   else {
				   System.out.println("Mail ID or Password is incorrect");
			   }
			   
		   } 
	   
	   public static void registeruser(Connection con) throws SQLException {
		   String query="insert into user(name,email,pin)values(?,?,?)";
		   System.out.println("Enter The Name: ");
		   String name=sc.next();
		   System.out.println("Enter The Email: ");
		   String email=sc.next();
		   System.out.println("Enter The Pin: ");
		   int pin=sc.nextInt();
		   PreparedStatement ps=con.prepareStatement(query);
		   ps.setString(1, name);
		   ps.setString(2, email);
		   ps.setInt(3, pin);
		   int rows=ps.executeUpdate();
		   if(rows>0) {
			   System.out.println("Registered Successfully");
		   }
		   }
	   
	   public static void loginuser(Connection con) throws SQLException {
		   System.out.println("Enter mail ID: ");
		   String email=sc.next();
		   System.out.println("Enter The Pin: ");
		   int pin=sc.nextInt();
		   String query="select * from user where email=? and pin=?";
		   PreparedStatement ps=con.prepareStatement(query);
		   ps.setString(1, email);
		   ps.setInt(2, pin);
		   ResultSet rs=ps.executeQuery();
		   if(rs.next()) {
			   System.out.println("Logged In Successfully");
			   int choice;
			   do {
				   System.out.println("Enter the choice: \n 1.Create Account \n 2.Login to Account \n 3.Logout");
				   choice=sc.nextInt();
				   switch(choice) {
				   case 1:{
					   createaccount(con);
					   break;
				   }
				   case 2:{
					   loginaccount(con);
					   break;
				   }
				   case 3:{
					   System.out.println("Thank you");
				   }
				   }
			   }while(choice!=3); {
			   }
		   }
		   else {
			   System.out.println("Username or Password is incorrect");
		   }
		   }
	   
	   public static void main(String[] args) throws SQLException{
		    int choice;
			String url="jdbc:mysql://localhost:3306/bankingsystem";
			String username="root";
			String password="tiger";
			Connection con=DriverManager.getConnection(url,username,password);
			do {
				System.out.println("Enter The Choice \n 1.Register \n 2.login \n 3.Exit");
				choice=sc.nextInt();
				switch(choice){
				case 1:{
					registeruser(con);
					break;
				}
				case 2:{
					loginuser(con);
					break;
				}
				case 3:{
					System.out.println("Thank You");
				}
				}
			}while(choice!=3);
	   }
}
