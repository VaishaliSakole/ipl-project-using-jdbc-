package com.tka.sep7;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class deleteoperation {

				public static void main(String[] args) {
					// TODO Auto-generated method stub
			String path="com.mysql.cj.jdbc.Driver";
			String url = "jdbc:mysql://localhost:3306/batch1271db?useSSL=false";
			String uname="root";
			String pwd="root";
			String  deletequery="delete from players1  where wickets=?";


			  try {
				Class.forName(path);//first step
//				System.out.println("driver class successfull ......");
				
				Connection conn=DriverManager.getConnection(url,uname,pwd);//second step
//				System.out.println("connection established successfully");
				
				
				

				
			  PreparedStatement pst=conn.prepareStatement(deletequery);
		
			 
			  pst.setInt(1, 2);
//			
			  
//			     System.out.println("statement created");
			     
			          int ack=pst.executeUpdate();
			          System.out.println(ack);

			          if(ack>0) {
			        	  System.out.println("data delete successfully"+ack);
			          }
			          else {
			        	  System.out.println("something want worng...");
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
					
			

