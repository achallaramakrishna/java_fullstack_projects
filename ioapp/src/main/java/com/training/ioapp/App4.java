package com.training.ioapp;

import java.io.FileReader;
import java.io.IOException;

/**
 * Hello world!
 *
 */
public class App4 
{
    public static void main( String[] args ) throws IOException
    {
       FileReader reader = new FileReader("c:\\test\\abc.txt");
       // read the file in bytes
       int data;
       while((data = reader.read())!=-1)
       {
    	   System.out.print((char)data);
       }
       
       reader.close();
    }
}
