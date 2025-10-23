package com.opencart.Utilities;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {


	Properties pro ;

public ReadConfig(){

File src=new File("C:\\ECLIIPSSE-WORKSPACE\\OPENCART_ECOMMERCE_LOCALHOST\\Configuration\\config.properties");

try {

	FileInputStream fis= new FileInputStream(src);
	pro=new Properties();
    pro.load(fis);

    } catch(Exception e){

	System.out.println("Exception is"+e.getMessage());

     }
  }
	public String getApplicationURL(){
	String url=pro.getProperty("BaseURL");
		return url;
		   }

	public String ChromePath(){
		String url=pro.getProperty("ChromePath");
			return url;
			   }

	public String FireFoxPath(){
		String url=pro.getProperty("FireFoxPath");
			return url;
			   }

	public String getIePath()
	          {
		String url=pro.getProperty("IePath");
			return url;
			   }














 }
