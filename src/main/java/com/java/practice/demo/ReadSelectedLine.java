package com.java.practice.demo;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.LineNumberReader;


/**
 * 
 * TODO:测试读取text
 *
 * @author Joe-Tester
 * @time 2021年3月28日
 * @file ReadSelectedLine.java
 */
public class ReadSelectedLine{
	
    /**
     * 读取文件指定行。
     */
    public static void main(String[] args) throws IOException {
        // 指定读取的行号 
        int lineNumber = 15;
        // 读取文件 
        File sourceFile = new File("C:\\Users\\Administrator\\test.txt");
        // 读取指定的行 
        readAppointedLineNumber(sourceFile, lineNumber);
        // 获取文件的内容的总行数 
        System.out.println(getTotalLines(sourceFile));
    }
    // 读取文件指定行。 
    static void readAppointedLineNumber(File sourceFile, int lineNumber)
            throws IOException {
        FileReader in = new FileReader(sourceFile);
        LineNumberReader reader = new LineNumberReader(in);
        String s = reader.readLine();
        if (lineNumber < 0 || lineNumber > getTotalLines(sourceFile)) {
            System.out.println("不在文件的行数范围之内。");
        }
        {
            while (s != null) {
System.out.println("当前行号为:"
                            + reader.getLineNumber());
                    reader.setLineNumber(15);
                    System.out.println("更改后行号为:"
                            + reader.getLineNumber());
                    System.out.println(s);
                    System.exit(0);     
                    s = reader.readLine();
            }
        }
        reader.close();
        in.close();
    }
    // 文件内容的总行数。 
    static int getTotalLines(File file) throws IOException {
        FileReader in = new FileReader(file);
        LineNumberReader reader = new LineNumberReader(in);
        String s = reader.readLine();
        int lines = 0;
        while (s != null) {
            lines++;
            s = reader.readLine();
        }
        reader.close();
        in.close();
        return lines;
    }
}