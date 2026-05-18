package com.training.ioapp;

import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Hello world!
 *
 */
public class App6 
{
    public static void main( String[] args ) throws IOException
    {
       FileOutputStream fos = new FileOutputStream("c:\\test\\data.txt");
       DataOutputStream dos = new DataOutputStream(fos);
    
       char ch = 'a';
       int num = 100;
       double dval = 3939.232;
       boolean stat = true;
       
       dos.writeChar(ch);
       dos.writeInt(num);
       dos.writeDouble(dval);
       dos.writeBoolean(stat);
    
       dos.close();
       fos.close();
       System.out.println("The end");
    }
}
