package com.training.ioapp;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Hello world!
 *
 */
public class App7 
{
    public static void main( String[] args ) throws IOException
    {
       FileInputStream fis = new FileInputStream("c:\\test\\data.txt");
       DataInputStream dis = new DataInputStream(fis);
    
       
       char ch = dis.readChar();
       int num = dis.readInt();
       double dval = dis.readDouble();
       boolean stat = dis.readBoolean();
       
       System.out.println(ch);
       System.out.println(num);
       System.out.println(dval);
       System.out.println(stat);
       
       
       dis.close();
       fis.close();
       System.out.println("The end");
    }
}
