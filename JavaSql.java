package com.nt.siva;

import java.sql.Statement;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;


public class JavaSql {

	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException, SQLException {
		Properties props=new Properties();
		props.load(new FileReader("driverinfo.properties"));
	    final String DBClS=props.getProperty("DBClS");
	    final String DBURL=props.getProperty("DBURL");
	    final String DBUSN=props.getProperty("DBUSN");
	    final String DBPWD=props.getProperty("DBPWD");
	    Scanner sc=new Scanner(System.in);
	    
	    Class.forName(DBClS);
	    Connection conn=DriverManager.getConnection(DBURL,DBUSN,DBPWD);
	    Statement st= conn.createStatement();
	    StringBuilder sb=new StringBuilder() ;
	    int index;
	    int line=1;
	    
	    while(true) {
	    	int line1 = 1;
	    	System.out.print("SQL> ");
	    	String query = sc.nextLine();

	    	while(!query.trim().endsWith(";")){
	    	    System.out.print("  " + (line1++) + " ");
	    	    query += " " + sc.nextLine();
	    	}
	    sb.append(query);
	    
	    
	    //for removing comma at last 
	    sb.deleteCharAt(sb.lastIndexOf(";"));
	    query=sb.toString();
	    
	    //for creating table
	    
	    if(query.trim().toUpperCase().startsWith("CREATE TABLE")){
	    	 st.execute(query)  ;
	        System.out.println("TABLE CREATED");
	    }
	    //for inserting rows
	    if(query.trim().toUpperCase().startsWith("INSERT INTO")){
	    	 st.execute(query)  ;
	        System.out.println(1+" "+"row created");
	    }
	    //for alter command
	    if(query.trim().toUpperCase().startsWith("ALTER TABLE")){
	        System.out.println("TABLE ALTERED");
	    }
	    
	    //for update command
	    
	    if(query.trim().toUpperCase().startsWith("UPDATE")){
	    	int count = st.executeUpdate(query)  ;
	        if(count==1) {
	        	System.out.println(1+" "+"row updated");
	        }else {
	        	System.out.println(count+" "+"rows updated");
	        }
	    }
	    
	    //for delete commmand
	    
	    if(query.trim().toUpperCase().startsWith("DELETE")){
	    	int count = st.executeUpdate(query)  ;
	    	if(count==1) {
	        System.out.println(1+" "+"row deleted");
	    }else {
	    	 System.out.println(count+" "+"row deleted");
	    	}
	    }
	    
	    //for rollback
	    if(query.trim().toUpperCase().startsWith("ROLLBACK")){
	    	System.out.println("Rollabck complete");
	    }
	    
	    //for commit
	    if(query.trim().toUpperCase().startsWith("COMMIT")){
	    	System.out.println("Commit complete");
	    }
	    
	    //for select command..
	    if(query.trim().toUpperCase().startsWith("SELECT")){
	    	ResultSet rs = st.executeQuery(query);

	int rowCount=0;

	if(rs.next()) {
		ResultSetMetaData rsmd = rs.getMetaData();

		int maxGap;
		String columnName,frmMsg;
		int columnCount = rsmd.getColumnCount();
		
		for(int i=1; i<=rsmd.getColumnCount(); i++) {
			columnName = rsmd.getColumnName(i);
			
			//retrieving max of column_size and column_name length
			maxGap = Math.max(rsmd.getPrecision(i), columnName.length());
			
			//printing column_name with the above max gap spaces
			if(rsmd.getColumnTypeName(i).toLowerCase().contains("varchar")) {
				frmMsg = "%-"+maxGap+"s ";
			}else {
				frmMsg = "%"+maxGap+"s ";
			}

			System.out.printf(frmMsg, columnName);
		}
		System.out.println();
		
		for(int i=1; i<=columnCount; i++) {
			columnName = rsmd.getColumnName(i);
			maxGap = Math.max(rsmd.getPrecision(i), columnName.length());
			
			StringBuilder sb1 = new StringBuilder();
			sb1.repeat("-", maxGap); //repeating - maxGap number of times
			System.out.print(sb1+" ");//printing all those multiple -'s
		}
		System.out.println();
		
		do {
			
			for(int i=1; i<=columnCount; i++) {
				columnName = rsmd.getColumnName(i);
				
				//retrieving max of column_size or column_name length
				maxGap = Math.max(rsmd.getPrecision(i), columnName.length());
				
				//printing column_value with the above max gap spaces
				if(rsmd.getColumnTypeName(i).toLowerCase().contains("varchar")) {
					frmMsg = "%-"+maxGap+"s ";
				}else {
					frmMsg = "%"+maxGap+"s ";
				}

				System.out.printf(frmMsg, rs.getString(i));
			}
			rowCount++;
			System.out.println();
			
		}while(rs.next());
	}
	
	if(rowCount==1){
		System.out.println("\n"+rowCount + " row selected.");
	}else{
		System.out.println("\n"+rowCount + " rows selected.");
	}
	
	    	
	    }
	    
	    if(query.equalsIgnoreCase("exit")) break;
	    
	}
	    st.close();
	    conn.close();
	}
}
