package com.nt.siva;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.Properties;

public class Get_properties {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		Properties props=new Properties();
		props.load(new FileReader("emp.properties"));
		String eno=props.getProperty("Ename");
		System.out.println(eno);

	}

	
}
