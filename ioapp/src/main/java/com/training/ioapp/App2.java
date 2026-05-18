package com.training.ioapp;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Hello world!
 *
 */
public class App2 
{
    public static void main( String[] args ) throws IOException
    {
       FileOutputStream fos = new FileOutputStream("c:\\test\\data.txt");
       int i=0;
       while (i<1000) {
    	   
    	   String test = "AI in education is revolutionizing learning through personalized tutoring, automated administrative tasks, and 24/7 support, while raising concerns about academic integrity and cognitive decline. It acts as a catalyst for efficiency, enabling customized curricula, but requires navigating challenges regarding data privacy and the potential loss of human connection.\r\n"
    	   		+ "\r\n"
    	   		+ "";
    	   byte[] bytes = test.getBytes();
    	   fos.write(bytes);
    	   i++;
       }
       fos.close();
       System.out.println("The end");
    }
}
