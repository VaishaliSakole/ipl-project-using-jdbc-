package com.tka.sep7;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class selectoperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String path="com.mysql.cj.jdbc.Driver";
String url = "jdbc:mysql://localhost:3306/batch1271db?useSSL=false";
String uname="root";
String pwd="root";
String  query="select*from players1";


  try {
	Class.forName(path);//first step
	System.out.println("driver class successfull ......");
	
	Connection conn=DriverManager.getConnection(url,uname,pwd);//second step
	
	System.out.println("connection established successfully");
	Statement st = conn.createStatement();
st.executeQuery(query);

ResultSet rs = st.executeQuery(query);

System.out.println("result set generated successfully");

List<players>db=new ArrayList<>();
while(rs.next()) {
	
	 String name=  rs.getString(1);
     int jr_number=rs.getInt(2);
     String spacilization =rs.getString(3);
     int runs=rs.getInt(4);
     int wickets=rs.getInt(5);
  
   
     String team_name=rs.getString(6);
     
    
     players player = new players(name, jr_number, spacilization,  wickets,runs, team_name);       
     db.add(player);
}
System.err.println("--------------------------------Display the detail of  players---------------------------");
System.out.printf("%-20s %-10s %-20s %-10s %-10s %-10s%n",
        "Name", "Jersey", "Role", "Runs", "Wickets", "Team");


System.out.println("-----------------------------------------------------------------------------------------");


for (players p : db) {
    System.out.printf("%-20s %-10d %-20s %-10d %-10d %-10s%n",
            p.getName(),
            p.getJr_number(),
            p.getSpacilization(),
            p.getRuns(),
            p.getWickets(),
            p.getTeam_name());
}



System.err.println("--------------------------------Display the detail of rcb players---------------------------");
System.out.printf("%-20s %-10s %-20s %-10s %-10s %-10s%n",
        "Name", "Jersey", "Role", "Runs", "Wickets", "Team");


System.out.println("--------------------------------------------------------------------------------------------");

for (players p : db) {
    if ("RCB".equalsIgnoreCase(p.getTeam_name())) {
        System.out.printf("%-20s %-10d %-20s %-10d %-10d %-10s%n",
                p.getName(),
                p.getJr_number(),
                p.getSpacilization(),
                p.getRuns(),
                p.getWickets(),
                p.getTeam_name());
    }
}

System.err.println("--------------------------------Display the detail of csk players---------------------------");
System.out.printf("%-20s %-10s %-20s %-10s %-10s %-10s%n",
        "Name", "Jersey", "Role", "Runs", "Wickets", "Team");

System.out.println("--------------------------------------------------------------------------------------------");
for (players p : db) {
    if ("CSK".equalsIgnoreCase(p.getTeam_name())) {
        System.out.printf("%-20s %-10d %-20s %-10d %-10d %-10s%n",
                p.getName(),
                p.getJr_number(),
                p.getSpacilization(),
                p.getRuns(),
                p.getWickets(),
                p.getTeam_name());
    }
    
}


System.err.println("--------------------------------Display the detail of pbks players---------------------------");
System.out.printf("%-20s %-10s %-20s %-10s %-10s %-10s%n",
        "Name", "Jersey", "Role", "Runs", "Wickets", "Team");
System.out.println("--------------------------------------------------------------------------------------------");
for (players p : db) {
    if ("PBKS".equalsIgnoreCase(p.getTeam_name())) {
        System.out.printf("%-20s %-10d %-20s %-10d %-10d %-10s%n",
                p.getName(),
                p.getJr_number(),
                p.getSpacilization(),
                p.getRuns(),
                p.getWickets(),
                p.getTeam_name());
    }
}
System.err.println("--------------------------------Display the detail of lsg players---------------------------");
System.out.printf("%-20s %-10s %-20s %-10s %-10s %-10s%n",
        "Name", "Jersey", "Role", "Runs", "Wickets", "Team");
System.out.println("--------------------------------------------------------------------------------------------");
for (players p : db) {
    if ("LSG".equalsIgnoreCase(p.getTeam_name())) {
        System.out.printf("%-20s %-10d %-20s %-10d %-10d %-10s%n",
                p.getName(),
                p.getJr_number(),
                p.getSpacilization(),
                p.getRuns(),
                p.getWickets(),
                p.getTeam_name());
    }
}
System.err.println("------------------------print the deatil whose runs is greater than 2700-------------------");

System.out.printf("%-20s %-10s %-20s %-10s %-10s %-10s%n",
        "Name", "Jersey", "Role", "Runs", "Wickets", "Team");
System.out.println("--------------------------------------------------------------------------------------------");

for (players p : db) {
    if (p.getRuns() > 2700) {   // condition added
        System.out.printf("%-20s %-10d %-20s %-10d %-10d %-10s%n",
                p.getName(),
                p.getJr_number(),
                p.getSpacilization(),
                p.getRuns(),
                p.getWickets(),
                p.getTeam_name());
    }
}

System.err.println("----------------------print the deatil spacilization is bowler------------------------------");

System.out.printf("%-20s %-10s %-20s %-10s %-10s %-10s%n",
        "Name", "Jersey", "Role", "Runs", "Wickets", "Team");
System.out.println("--------------------------------------------------------------------------------------------");

for (players p : db) {
    if ("Bowler".equalsIgnoreCase(p.getSpacilization())) {
        System.out.printf("%-20s %-10d %-20s %-10d %-10d %-10s%n",
                p.getName(),
                p.getJr_number(),
                p.getSpacilization(),
                p.getRuns(),
                p.getWickets(),
                p.getTeam_name());
    }
}
System.err.println("----------------------print the deatil whose wickets is 0------------------------------");

System.out.printf("%-20s %-10s %-20s %-10s %-10s %-10s%n",
        "Name", "Jersey", "Role", "Runs", "Wickets", "Team");
System.out.println("--------------------------------------------------------------------------------------------");



for (players p : db) {
     if (p.getWickets() == 0) {
    
        System.out.printf("%-20s %-10d %-20s %-10d %-10d %-10s%n",
                p.getName(),
                p.getJr_number(),
                p.getSpacilization(),
                p.getRuns(),
                p.getWickets(),
                p.getTeam_name());
    }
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