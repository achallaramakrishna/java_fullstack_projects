package com.training.ioapp;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

/**
 * Hello world!
 *
 */
public class App3 
{
    public static void main( String[] args ) throws IOException
    {
       FileInputStream fis = new FileInputStream("c:\\test\\data.txt");
       BufferedInputStream bis = new BufferedInputStream(fis);
       // read the file in bytes
       
       int data;
       while((data = bis.read())!=-1) {
    	   System.out.print((char)data);
    	   
       }
       fis.close();
    }
}
