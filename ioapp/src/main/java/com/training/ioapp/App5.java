package com.training.ioapp;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Hello world!
 *
 */
public class App5 
{
    public static void main( String[] args ) throws IOException
    {
       FileInputStream fis = new FileInputStream("c:\\test\\python_flyer.png");
       FileOutputStream fos = new FileOutputStream("c:\\test\\python_flyer1.png");
       
       int data;
       while((data = fis.read())!=-1) {
    	   fos.write(data);
       }
       fis.close();
       fos.close();
    }
}
