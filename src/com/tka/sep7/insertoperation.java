package com.tka.sep7;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class insertoperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String path="com.mysql.cj.jdbc.Driver";
String url = "jdbc:mysql://localhost:3306/batch1271db?useSSL=false";
String uname="root";
String pwd="root";
String  insertquery="INSERT INTO players1 VALUES(?,?,?,?,?,?)";


  try {
	Class.forName(path);//first step
//	System.out.println("driver class successfull ......");
	
	Connection conn=DriverManager.getConnection(url,uname,pwd);//second step
//	System.out.println("connection established successfully");
	
	
	

	
  PreparedStatement pst=conn.prepareStatement(insertquery);
  pst.setString(1,"virat");
  pst.setInt(2,18);
  pst.setString(3," batter");
  pst.setInt(4,1862);
  pst.setInt(5, 2);
  pst.setString(6,"RCB");
  
//     System.out.println("statement created");
     
          int ack=pst.executeUpdate();
          System.out.println(ack);

          if(ack>0) {
        	  System.out.println("data inserted successfully"+ack);
          }
          else {
        	  System.out.println("something wnat worng...");
          }


  } catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}

		}
		


	
}
