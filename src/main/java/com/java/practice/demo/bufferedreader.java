package com.java.practice.demo;

import java.io.*;  
  
/**
 * 文件流，字节流读
 * @author qguan
 *
 */
public class bufferedreader {  
    
  public static void main(String args[]) {  
    BufferedReader br = null;  
    BufferedReader br2 = null;  
    try {  
      br = new BufferedReader(new FileReader("C:\\Users\\Administrator\\test.txt"));  
      // The first way of reading the file  
      System.out.println("Reading the file using readLine() method: ");  
      String contentLine = br.readLine();  
      while (contentLine != null) {  
        System.out.println(contentLine);  
        contentLine = br.readLine();  
      }  
      br2 = new BufferedReader(new FileReader("C:\\Users\\Administrator\\test.txt"));  
      // The second way of reading the file  
      System.out.println("Reading the file using read() method: ");  
      int num = 0;  
      char ch;  
      while ((num = br2.read()) != -1) {  
        ch = (char) num;  
        System.out.print(ch);  
      }  
    } catch (FileNotFoundException e) {  
      e.printStackTrace();  
    } catch (IOException e) {  
      e.printStackTrace();  
    } finally {  
      try {  
        if (br != null) {  
          br.close();  
        }  
        if (br2 != null) {  
          br2.close();  
        }  
      } catch (IOException e) {  
        System.out.println("Error in closing the BufferedReader");  
      }  
    }  
  }  
}