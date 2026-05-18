package com.training.ioapp;

import java.io.FileInputStream;
import java.io.IOException;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws IOException
    {
       FileInputStream fis = new FileInputStream("c:\\test\\data.txt");
       // read the file in bytes
       
       int data;
       while((data = fis.read())!=-1) {
    	   System.out.print((char)data);
    	   
       }
       fis.close();
    }
}
